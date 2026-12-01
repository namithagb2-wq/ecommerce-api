
package com.j33.ecommerce.service;

import com.j33.ecommerce.entity.Wishlist;

public interface WishlistService {

    Wishlist addProduct(Long userId, Long productId);

    Wishlist getWishlist(Long userId);

    Wishlist removeProduct(Long userId, Long productId);

    void clearWishlist(Long userId);
}
