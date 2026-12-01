
package com.j33.ecommerce.service;

import java.util.List;

import com.j33.ecommerce.entity.Review;

public interface ReviewService {

    Review addReview(Long userId, Long productId,
                     Integer rating, String comment);

    List<Review> getProductReviews(Long productId);

    List<Review> getUserReviews(Long userId);

    Review updateReview(Long reviewId, Long userId,
                        Integer rating, String comment);

    void deleteReview(Long reviewId, Long userId);
}
