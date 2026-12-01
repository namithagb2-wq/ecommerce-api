
package com.j33.ecommerce.service.impl;

import java.util.ArrayList;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.j33.ecommerce.entity.Product;
import com.j33.ecommerce.entity.User;
import com.j33.ecommerce.entity.Wishlist;
import com.j33.ecommerce.entity.WishlistItem;
import com.j33.ecommerce.repository.ProductRepository;
import com.j33.ecommerce.repository.UserRepository;
import com.j33.ecommerce.repository.WishlistRepository;
import com.j33.ecommerce.service.WishlistService;

@Service
@Transactional
public class WishlistServiceImpl implements WishlistService {

    private final WishlistRepository wishlistRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public WishlistServiceImpl(
            WishlistRepository wishlistRepository,
            ProductRepository productRepository,
            UserRepository userRepository) {

        this.wishlistRepository = wishlistRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    private Wishlist getOrCreateWishlist(Long userId) {

        return wishlistRepository.findByUser_Id(userId)
                .orElseGet(() -> {

                    User user = userRepository.findById(userId)
                            .orElseThrow(() ->
                                    new RuntimeException("User not found"));

                    Wishlist wishlist = new Wishlist();
                    wishlist.setUser(user);
                    wishlist.setItems(new ArrayList<>());

                    return wishlistRepository.save(wishlist);
                });
    }

    @Override
    public Wishlist addProduct(Long userId, Long productId) {

        if (productId == null || productId <= 0) {
            throw new RuntimeException("Invalid product ID");
        }

        Wishlist wishlist = getOrCreateWishlist(userId);

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        boolean alreadyExists = wishlist.getItems().stream()
                .anyMatch(item ->
                        item.getProduct().getId().equals(productId));

        if (alreadyExists) {
            throw new RuntimeException(
                    "Product already exists in wishlist");
        }

        WishlistItem item = new WishlistItem();
        item.setWishlist(wishlist);
        item.setProduct(product);

        wishlist.getItems().add(item);

        return wishlistRepository.save(wishlist);
    }

    @Override
    public Wishlist getWishlist(Long userId) {

        Wishlist wishlist = getOrCreateWishlist(userId);

        wishlist.getItems().size();

        return wishlist;
    }

    @Override
    public Wishlist removeProduct(Long userId, Long productId) {

        Wishlist wishlist = wishlistRepository.findByUser_Id(userId)
                .orElseThrow(() ->
                        new RuntimeException("Wishlist not found"));

        boolean removed = wishlist.getItems().removeIf(item ->
                item.getProduct().getId().equals(productId));

        if (!removed) {
            throw new RuntimeException(
                    "Product not found in wishlist");
        }

        return wishlistRepository.save(wishlist);
    }

    @Override
    public void clearWishlist(Long userId) {

        Wishlist wishlist = wishlistRepository.findByUser_Id(userId)
                .orElseThrow(() ->
                        new RuntimeException("Wishlist not found"));

        wishlist.getItems().clear();

        wishlistRepository.save(wishlist);
    }
}
