
package com.j33.ecommerce.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.j33.ecommerce.entity.Coupon;
import com.j33.ecommerce.service.CouponService;

@RestController
@RequestMapping("/api/coupons")
public class CouponController {

    private final CouponService couponService;

    public CouponController(CouponService couponService) {
        this.couponService = couponService;
    }

    // Create coupon
    @PostMapping
    public ResponseEntity<Coupon> createCoupon(
            @RequestBody Coupon coupon) {

        return ResponseEntity.ok(
                couponService.createCoupon(coupon));
    }

    // Get all coupons
    @GetMapping
    public ResponseEntity<List<Coupon>> getAllCoupons() {

        return ResponseEntity.ok(
                couponService.getAllCoupons());
    }

    // Get coupon by ID
    @GetMapping("/{id}")
    public ResponseEntity<Coupon> getCouponById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                couponService.getCouponById(id));
    }

    // Update coupon
    @PutMapping("/{id}")
    public ResponseEntity<Coupon> updateCoupon(
            @PathVariable Long id,
            @RequestBody Coupon coupon) {

        return ResponseEntity.ok(
                couponService.updateCoupon(id, coupon));
    }

    // Delete coupon
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCoupon(
            @PathVariable Long id) {

        couponService.deleteCoupon(id);

        return ResponseEntity.ok(
                "Coupon deleted successfully");
    }

    // Calculate discount
    @PostMapping("/calculate")
    public ResponseEntity<Map<String, Double>> calculateDiscount(
            @RequestParam String couponCode,
            @RequestParam Double orderAmount) {

        Double discount = couponService.calculateDiscount(
                couponCode, orderAmount);

        Double finalAmount = orderAmount - discount;

        return ResponseEntity.ok(Map.of(
                "orderAmount", orderAmount,
                "discount", discount,
                "finalAmount", finalAmount
        ));
    }
}
