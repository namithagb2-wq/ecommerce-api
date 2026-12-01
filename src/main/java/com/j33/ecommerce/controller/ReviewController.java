
package com.j33.ecommerce.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.j33.ecommerce.dto.ReviewRequest;
import com.j33.ecommerce.entity.Review;
import com.j33.ecommerce.service.ReviewService;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    // ADD REVIEW
    @PostMapping("/{userId}")
    public ResponseEntity<Review> addReview(
            @PathVariable Long userId,
            @RequestBody ReviewRequest request) {

        Review review = reviewService.addReview(
                userId,
                request.getProductId(),
                request.getRating(),
                request.getComment()
        );

        return ResponseEntity.ok(review);
    }

    // GET PRODUCT REVIEWS
    @GetMapping("/product/{productId}")
    public ResponseEntity<List<Review>> getProductReviews(
            @PathVariable Long productId) {

        return ResponseEntity.ok(
                reviewService.getProductReviews(productId));
    }

    // GET USER REVIEWS
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Review>> getUserReviews(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                reviewService.getUserReviews(userId));
    }

    // UPDATE REVIEW
    @PutMapping("/{reviewId}/user/{userId}")
    public ResponseEntity<Review> updateReview(
            @PathVariable Long reviewId,
            @PathVariable Long userId,
            @RequestBody ReviewRequest request) {

        Review review = reviewService.updateReview(
                reviewId,
                userId,
                request.getRating(),
                request.getComment()
        );

        return ResponseEntity.ok(review);
    }

    // DELETE REVIEW
    @DeleteMapping("/{reviewId}/user/{userId}")
    public ResponseEntity<String> deleteReview(
            @PathVariable Long reviewId,
            @PathVariable Long userId) {

        reviewService.deleteReview(reviewId, userId);

        return ResponseEntity.ok("Review deleted successfully");
    }
}
