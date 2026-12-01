
package com.j33.ecommerce.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.j33.ecommerce.entity.Cart;
import com.j33.ecommerce.entity.CartItem;
import com.j33.ecommerce.entity.Order;
import com.j33.ecommerce.entity.OrderItem;
import com.j33.ecommerce.entity.Product;
import com.j33.ecommerce.entity.Inventory;

import com.j33.ecommerce.repository.CartRepository;
import com.j33.ecommerce.repository.OrderRepository;
import com.j33.ecommerce.repository.ProductRepository;
import com.j33.ecommerce.repository.InventoryRepository;

import com.j33.ecommerce.service.OrderService;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;

    public OrderServiceImpl(
            OrderRepository orderRepository,
            CartRepository cartRepository,
            ProductRepository productRepository,
            InventoryRepository inventoryRepository) {

        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.inventoryRepository = inventoryRepository;
    }

    @Override
    public Order placeOrder(Long userId) {

        Cart cart = cartRepository.findByUser_Id(userId)
                .orElseThrow(() ->
                        new RuntimeException("Cart not found"));

        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        Order order = new Order();
        order.setUser(cart.getUser());
        order.setStatus("PENDING");

        double totalAmount = 0;

        for (CartItem cartItem : cart.getItems()) {

            Product product = cartItem.getProduct();
            int quantity = cartItem.getQuantity();

            if (quantity <= 0) {
                throw new RuntimeException("Invalid quantity");
            }

            Inventory inventory = inventoryRepository
                    .findByProduct_Id(product.getId())
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Inventory not found for "
                                            + product.getName()));

            if (product.getStockQuantity() < quantity ||
                    inventory.getAvailableQuantity() < quantity) {

                throw new RuntimeException(
                        "Insufficient stock for " + product.getName());
            }

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(quantity);
            orderItem.setPrice(product.getPrice());

            order.getItems().add(orderItem);

            totalAmount += product.getPrice() * quantity;

            int remainingStock =
                    product.getStockQuantity() - quantity;

            product.setStockQuantity(remainingStock);
            inventory.setAvailableQuantity(remainingStock);

            productRepository.save(product);
            inventoryRepository.save(inventory);
        }

        order.setTotalAmount(totalAmount);

        Order savedOrder = orderRepository.save(order);

        cart.getItems().clear();
        cartRepository.save(cart);

        return savedOrder;
    }

    @Override
    public Order getOrderById(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        order.getItems().size();

        return order;
    }

    @Override
    public List<Order> getOrdersByUser(Long userId) {

        List<Order> orders =
                orderRepository.findByUser_Id(userId);

        for (Order order : orders) {
            order.getItems().size();
        }

        return orders;
    }

    @Override
    public Order updateOrderStatus(Long orderId, String status) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        // Prevent updating cancelled orders
        if ("CANCELLED".equals(order.getStatus())) {
            throw new RuntimeException(
                    "Cancelled orders cannot be updated");
        }

        // Prevent updating delivered orders
        if ("DELIVERED".equals(order.getStatus())) {
            throw new RuntimeException(
                    "Delivered orders cannot be updated");
        }

        // Validate the requested status
        List<String> allowedStatuses = List.of(
                "PENDING",
                "CONFIRMED",
                "PROCESSING",
                "SHIPPED",
                "DELIVERED",
                "CANCELLED"
        );

        if (status == null ||
                !allowedStatuses.contains(status.toUpperCase())) {

            throw new RuntimeException("Invalid order status");
        }

        order.setStatus(status.toUpperCase());

        return orderRepository.save(order);
    }

    @Override
    public void cancelOrder(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        if ("CANCELLED".equals(order.getStatus())) {
            throw new RuntimeException(
                    "Order is already cancelled");
        }

        if ("DELIVERED".equals(order.getStatus())) {
            throw new RuntimeException(
                    "Delivered orders cannot be cancelled");
        }

        for (OrderItem item : order.getItems()) {

            Product product = item.getProduct();

            Inventory inventory = inventoryRepository
                    .findByProduct_Id(product.getId())
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Inventory not found for "
                                            + product.getName()));

            int restoredStock =
                    inventory.getAvailableQuantity()
                            + item.getQuantity();

            inventory.setAvailableQuantity(restoredStock);
            product.setStockQuantity(restoredStock);

            inventoryRepository.save(inventory);
            productRepository.save(product);
        }

        order.setStatus("CANCELLED");

        orderRepository.save(order);
    }
}
