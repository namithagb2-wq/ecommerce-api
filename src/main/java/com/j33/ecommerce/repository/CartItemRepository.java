
package com.j33.ecommerce.repository;

import java.util.Optional;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.j33.ecommerce.entity.CartItem;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    // Find a cart item using cart ID and product ID
    Optional<CartItem> findByCart_IdAndProduct_Id(
            Long cartId, Long productId);

    // Find all items belonging to a cart
    List<CartItem> findByCart_Id(Long cartId);

    // Delete all items belonging to a cart
    void deleteByCart_Id(Long cartId);
}
