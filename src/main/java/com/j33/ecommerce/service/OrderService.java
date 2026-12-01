
package com.j33.ecommerce.service;

import java.util.List;

import com.j33.ecommerce.entity.Order;

public interface OrderService {

    Order placeOrder(Long userId);

    Order getOrderById(Long orderId);

    List<Order> getOrdersByUser(Long userId);

    Order updateOrderStatus(Long orderId, String status);

    void cancelOrder(Long orderId);
}
