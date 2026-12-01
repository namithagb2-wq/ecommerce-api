
package com.j33.ecommerce.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.j33.ecommerce.dto.AddCartRequest;
import com.j33.ecommerce.dto.UpdateCartItemRequest;
import com.j33.ecommerce.entity.Cart;
import com.j33.ecommerce.service.CartService;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // GET CART
    @GetMapping("/{userId}")
    public ResponseEntity<Cart> getCart(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                cartService.getCart(userId));
    }

    // ADD PRODUCT TO CART
    @PostMapping("/{userId}/add")
    public ResponseEntity<Cart> addToCart(
            @PathVariable Long userId,
            @RequestBody AddCartRequest request) {

        Cart cart = cartService.addToCart(
                userId,
                request.getProductId(),
                request.getQuantity());

        return ResponseEntity.ok(cart);
    }

    // UPDATE CART ITEM
    @PutMapping("/{userId}/update/{productId}")
    public ResponseEntity<Cart> updateCartItem(
            @PathVariable Long userId,
            @PathVariable Long productId,
            @RequestBody UpdateCartItemRequest request) {

        Cart cart = cartService.updateCartItem(
                userId,
                productId,
                request.getQuantity());

        return ResponseEntity.ok(cart);
    }

    // REMOVE PRODUCT FROM CART
    @DeleteMapping("/{userId}/remove/{productId}")
    public ResponseEntity<String> removeCartItem(
            @PathVariable Long userId,
            @PathVariable Long productId) {

        cartService.removeCartItem(userId, productId);

        return ResponseEntity.ok(
                "Product removed from cart successfully");
    }

    // CLEAR CART
    @DeleteMapping("/{userId}/clear")
    public ResponseEntity<String> clearCart(
            @PathVariable Long userId) {

        cartService.clearCart(userId);

        return ResponseEntity.ok(
                "Cart cleared successfully");
    }
}
