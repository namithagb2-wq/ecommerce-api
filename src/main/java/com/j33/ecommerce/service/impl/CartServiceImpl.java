
package com.j33.ecommerce.service.impl;

import java.util.ArrayList;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.j33.ecommerce.entity.Cart;
import com.j33.ecommerce.entity.CartItem;
import com.j33.ecommerce.entity.Product;
import com.j33.ecommerce.entity.User;

import com.j33.ecommerce.repository.CartRepository;
import com.j33.ecommerce.repository.ProductRepository;
import com.j33.ecommerce.repository.UserRepository;

import com.j33.ecommerce.service.CartService;

@Service
@Transactional
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public CartServiceImpl(
            CartRepository cartRepository,
            ProductRepository productRepository,
            UserRepository userRepository) {

        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    // CREATE CART
    private Cart createCart(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Cart cart = new Cart();
        cart.setUser(user);
        cart.setItems(new ArrayList<>());

        return cartRepository.save(cart);
    }

    // ADD PRODUCT TO CART
    @Override
    public Cart addToCart(
            Long userId, Long productId, Integer quantity) {

        if (productId == null || productId <= 0) {
            throw new RuntimeException("Invalid product ID");
        }

        if (quantity == null || quantity <= 0) {
            throw new RuntimeException(
                    "Quantity must be greater than zero");
        }

        Cart cart = cartRepository.findByUser_Id(userId)
                .orElseGet(() -> createCart(userId));

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        CartItem item = cart.getItems().stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst()
                .orElse(null);

        int newQuantity = quantity;

        if (item != null) {
            newQuantity += item.getQuantity();
        }

        if (product.getStockQuantity() == null ||
                newQuantity > product.getStockQuantity()) {
            throw new RuntimeException("Insufficient product stock");
        }

        if (item != null) {
            item.setQuantity(newQuantity);
        } else {
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setProduct(product);
            newItem.setQuantity(quantity);

            cart.getItems().add(newItem);
        }

        return cartRepository.save(cart);
    }

    // GET USER CART
    @Override
    public Cart getCart(Long userId) {

        return cartRepository.findByUser_Id(userId)
                .orElseGet(() -> createCart(userId));
    }

    // UPDATE CART ITEM
    @Override
    public Cart updateCartItem(
            Long userId, Long productId, Integer quantity) {

        if (quantity == null || quantity <= 0) {
            throw new RuntimeException(
                    "Quantity must be greater than zero");
        }

        Cart cart = cartRepository.findByUser_Id(userId)
                .orElseThrow(() ->
                        new RuntimeException("Cart not found"));

        CartItem item = cart.getItems().stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Cart item not found"));

        Product product = item.getProduct();

        if (product.getStockQuantity() == null ||
                quantity > product.getStockQuantity()) {
            throw new RuntimeException("Insufficient product stock");
        }

        item.setQuantity(quantity);

        return cartRepository.save(cart);
    }

    // REMOVE PRODUCT FROM CART
    @Override
    public void removeCartItem(Long userId, Long productId) {

        Cart cart = cartRepository.findByUser_Id(userId)
                .orElseThrow(() ->
                        new RuntimeException("Cart not found"));

        CartItem item = cart.getItems().stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Cart item not found"));

        cart.getItems().remove(item);
    }

    // CLEAR ENTIRE CART
    @Override
    public void clearCart(Long userId) {

        Cart cart = cartRepository.findByUser_Id(userId)
                .orElseThrow(() ->
                        new RuntimeException("Cart not found"));

        cart.getItems().clear();
    }
}
