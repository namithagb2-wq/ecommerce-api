
package com.j33.ecommerce.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.j33.ecommerce.entity.Wishlist;
import com.j33.ecommerce.service.WishlistService;

@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {

    private final WishlistService wishlistService;

    public WishlistController(WishlistService wishlistService) {
        this.wishlistService = wishlistService;
    }

    // Add product to wishlist
    @PostMapping("/{userId}/add/{productId}")
    public ResponseEntity<Wishlist> addProduct(
            @PathVariable Long userId,
            @PathVariable Long productId) {

        return ResponseEntity.ok(
                wishlistService.addProduct(userId, productId));
    }

    // Get user's wishlist
    @GetMapping("/{userId}")
    public ResponseEntity<Wishlist> getWishlist(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                wishlistService.getWishlist(userId));
    }

    // Remove product from wishlist
    @DeleteMapping("/{userId}/remove/{productId}")
    public ResponseEntity<Wishlist> removeProduct(
            @PathVariable Long userId,
            @PathVariable Long productId) {

        return ResponseEntity.ok(
                wishlistService.removeProduct(userId, productId));
    }

    // Clear wishlist
    @DeleteMapping("/{userId}/clear")
    public ResponseEntity<String> clearWishlist(
            @PathVariable Long userId) {

        wishlistService.clearWishlist(userId);

        return ResponseEntity.ok("Wishlist cleared successfully");
    }
}
