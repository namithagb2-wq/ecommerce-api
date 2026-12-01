
package com.j33.ecommerce.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.j33.ecommerce.entity.Product;
import com.j33.ecommerce.entity.Review;
import com.j33.ecommerce.entity.User;
import com.j33.ecommerce.repository.ProductRepository;
import com.j33.ecommerce.repository.ReviewRepository;
import com.j33.ecommerce.repository.UserRepository;
import com.j33.ecommerce.service.ReviewService;

@Service
@Transactional
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public ReviewServiceImpl(
            ReviewRepository reviewRepository,
            ProductRepository productRepository,
            UserRepository userRepository) {

        this.reviewRepository = reviewRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    // ADD REVIEW
    @Override
    public Review addReview(
            Long userId, Long productId,
            Integer rating, String comment) {

        if (rating == null || rating < 1 || rating > 5) {
            throw new RuntimeException("Rating must be between 1 and 5");
        }

        if (reviewRepository.existsByUser_IdAndProduct_Id(userId, productId)) {
            throw new RuntimeException("You have already reviewed this product");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Review review = new Review();
        review.setUser(user);
        review.setProduct(product);
        review.setRating(rating);
        review.setComment(comment);

        return reviewRepository.save(review);
    }

    // GET PRODUCT REVIEWS
    @Override
    @Transactional(readOnly = true)
    public List<Review> getProductReviews(Long productId) {

        if (!productRepository.existsById(productId)) {
            throw new RuntimeException("Product not found");
        }

        return reviewRepository.findByProduct_Id(productId);
    }

    // GET USER REVIEWS
    @Override
    @Transactional(readOnly = true)
    public List<Review> getUserReviews(Long userId) {

        if (!userRepository.existsById(userId)) {
            throw new RuntimeException("User not found");
        }

        return reviewRepository.findByUser_Id(userId);
    }

    // UPDATE REVIEW
    @Override
    public Review updateReview(
            Long reviewId, Long userId,
            Integer rating, String comment) {

        if (rating == null || rating < 1 || rating > 5) {
            throw new RuntimeException("Rating must be between 1 and 5");
        }

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        if (!review.getUser().getId().equals(userId)) {
            throw new RuntimeException("You cannot update another user's review");
        }

        review.setRating(rating);
        review.setComment(comment);

        return reviewRepository.save(review);
    }

    // DELETE REVIEW
    @Override
    public void deleteReview(Long reviewId, Long userId) {

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        if (!review.getUser().getId().equals(userId)) {
            throw new RuntimeException("You cannot delete another user's review");
        }

        reviewRepository.delete(review);
    }
}
      