
package com.j33.ecommerce.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.j33.ecommerce.entity.Coupon;
import com.j33.ecommerce.repository.CouponRepository;
import com.j33.ecommerce.service.CouponService;

@Service
@Transactional
public class CouponServiceImpl implements CouponService {

    private final CouponRepository couponRepository;

    public CouponServiceImpl(CouponRepository couponRepository) {
        this.couponRepository = couponRepository;
    }

    @Override
    public Coupon createCoupon(Coupon coupon) {

        if (coupon.getCode() == null ||
                coupon.getCode().trim().isEmpty()) {
            throw new RuntimeException("Coupon code is required");
        }

        String code = coupon.getCode().trim().toUpperCase();

        if (couponRepository.existsByCode(code)) {
            throw new RuntimeException("Coupon already exists");
        }

        if (coupon.getDiscountType() == null ||
                (!coupon.getDiscountType().equalsIgnoreCase("PERCENTAGE")
                && !coupon.getDiscountType().equalsIgnoreCase("FIXED"))) {
            throw new RuntimeException(
                    "Discount type must be PERCENTAGE or FIXED");
        }

        if (coupon.getDiscountValue() == null ||
                coupon.getDiscountValue() <= 0) {
            throw new RuntimeException("Invalid discount value");
        }

        if (coupon.getDiscountType().equalsIgnoreCase("PERCENTAGE")
                && coupon.getDiscountValue() > 100) {
            throw new RuntimeException(
                    "Percentage discount cannot exceed 100");
        }

        if (coupon.getMinimumOrderAmount() != null
                && coupon.getMinimumOrderAmount() < 0) {
            throw new RuntimeException(
                    "Minimum order amount cannot be negative");
        }

        if (coupon.getUsageLimit() != null
                && coupon.getUsageLimit() <= 0) {
            throw new RuntimeException(
                    "Usage limit must be greater than zero");
        }

        coupon.setCode(code);
        coupon.setDiscountType(
                coupon.getDiscountType().toUpperCase());

        if (coupon.getUsedCount() == null) {
            coupon.setUsedCount(0);
        }

        if (coupon.getActive() == null) {
            coupon.setActive(true);
        }

        return couponRepository.save(coupon);
    }

    @Override
    public List<Coupon> getAllCoupons() {

        return couponRepository.findAll();
    }

    @Override
    public Coupon getCouponById(Long id) {

        return couponRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Coupon not found"));
    }

    @Override
    public Coupon updateCoupon(Long id, Coupon coupon) {

        Coupon existingCoupon = getCouponById(id);

        if (coupon.getCode() == null ||
                coupon.getCode().trim().isEmpty()) {
            throw new RuntimeException("Coupon code is required");
        }

        String newCode = coupon.getCode().trim().toUpperCase();

        if (!existingCoupon.getCode().equalsIgnoreCase(newCode)
                && couponRepository.existsByCode(newCode)) {
            throw new RuntimeException("Coupon code already exists");
        }

        if (coupon.getDiscountType() == null ||
                (!coupon.getDiscountType().equalsIgnoreCase("PERCENTAGE")
                && !coupon.getDiscountType().equalsIgnoreCase("FIXED"))) {
            throw new RuntimeException(
                    "Discount type must be PERCENTAGE or FIXED");
        }

        if (coupon.getDiscountValue() == null ||
                coupon.getDiscountValue() <= 0) {
            throw new RuntimeException("Invalid discount value");
        }

        if (coupon.getDiscountType().equalsIgnoreCase("PERCENTAGE")
                && coupon.getDiscountValue() > 100) {
            throw new RuntimeException(
                    "Percentage discount cannot exceed 100");
        }

        existingCoupon.setCode(newCode);
        existingCoupon.setDescription(coupon.getDescription());
        existingCoupon.setDiscountType(
                coupon.getDiscountType().toUpperCase());
        existingCoupon.setDiscountValue(coupon.getDiscountValue());
        existingCoupon.setMinimumOrderAmount(
                coupon.getMinimumOrderAmount());
        existingCoupon.setExpiryDate(coupon.getExpiryDate());
        existingCoupon.setUsageLimit(coupon.getUsageLimit());
        existingCoupon.setActive(coupon.getActive());

        return couponRepository.save(existingCoupon);
    }

    @Override
    public void deleteCoupon(Long id) {

        Coupon coupon = getCouponById(id);

        couponRepository.delete(coupon);
    }

    @Override
    public Double calculateDiscount(
            String couponCode, Double orderAmount) {

        if (couponCode == null || couponCode.trim().isEmpty()) {
            throw new RuntimeException("Coupon code is required");
        }

        if (orderAmount == null || orderAmount <= 0) {
            throw new RuntimeException("Invalid order amount");
        }

        Coupon coupon = couponRepository
                .findByCode(couponCode.trim().toUpperCase())
                .orElseThrow(() ->
                        new RuntimeException("Invalid coupon code"));

        if (!Boolean.TRUE.equals(coupon.getActive())) {
            throw new RuntimeException("Coupon is inactive");
        }

        if (coupon.getExpiryDate() != null
                && coupon.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Coupon has expired");
        }

        if (coupon.getUsageLimit() != null
                && coupon.getUsedCount() >= coupon.getUsageLimit()) {
            throw new RuntimeException("Coupon usage limit reached");
        }

        if (coupon.getMinimumOrderAmount() != null
                && orderAmount < coupon.getMinimumOrderAmount()) {
            throw new RuntimeException(
                    "Minimum order amount not reached");
        }

        double discount;

        if (coupon.getDiscountType().equalsIgnoreCase("PERCENTAGE")) {
            discount = orderAmount * coupon.getDiscountValue() / 100.0;
        } else {
            discount = coupon.getDiscountValue();
        }

        return Math.min(discount, orderAmount);
    }
}
