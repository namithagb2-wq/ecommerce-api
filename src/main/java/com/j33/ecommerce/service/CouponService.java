
package com.j33.ecommerce.service;

import java.util.List;

import com.j33.ecommerce.entity.Coupon;

public interface CouponService {

    Coupon createCoupon(Coupon coupon);

    List<Coupon> getAllCoupons();

    Coupon getCouponById(Long id);

    Coupon updateCoupon(Long id, Coupon coupon);

    void deleteCoupon(Long id);

    Double calculateDiscount(String couponCode, Double orderAmount);

}
