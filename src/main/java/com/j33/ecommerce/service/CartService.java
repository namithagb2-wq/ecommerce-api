
package com.j33.ecommerce.service;

import com.j33.ecommerce.entity.Cart;

public interface CartService {

    Cart addToCart(Long userId, Long productId, Integer quantity);

    Cart getCart(Long userId);

    Cart updateCartItem(Long userId, Long productId, Integer quantity);

    void removeCartItem(Long userId, Long productId);

    void clearCart(Long userId);
}
