package com.desafio.coupon.service;

import com.desafio.coupon.domain.Coupon;
import com.desafio.coupon.dto.CouponDTO;
import com.desafio.coupon.repository.CouponRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class CouponService {

    private final CouponRepository couponRepository;

    @Transactional
    public CouponDTO createCoupon(CouponDTO dto) {
        // Business Rule: Validate expiration date is not in the past
        if (dto.getExpirationDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Expiration date cannot be in the past");
        }

        // Business Rule: Sanitize code (remove special characters)
        String sanitizedCode = dto.getCode().replaceAll("[^a-zA-Z0-9]", "");
        
        // Business Rule: Code standard length of 6 characters
        if (sanitizedCode.length() != 6) {
             throw new IllegalArgumentException("Coupon code must be exactly 6 alphanumeric characters");
        }

        Coupon coupon = Coupon.builder()
                .code(sanitizedCode)
                .description(dto.getDescription())
                .discountValue(dto.getDiscountValue())
                .expirationDate(dto.getExpirationDate())
                .active(true)
                .build();

        Coupon savedCoupon = couponRepository.save(coupon);
        
        return toDTO(savedCoupon);
    }

    @Transactional
    public void deleteCoupon(Long id) {
        // Business Rule: Check if exists and is active
        Coupon coupon = couponRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new EntityNotFoundException("Coupon not found or already deleted"));

        // Business Rule: Soft delete
        coupon.setActive(false);
        couponRepository.save(coupon);
    }

    private CouponDTO toDTO(Coupon coupon) {
        return CouponDTO.builder()
                .id(coupon.getId())
                .code(coupon.getCode())
                .description(coupon.getDescription())
                .discountValue(coupon.getDiscountValue())
                .expirationDate(coupon.getExpirationDate())
                .build();
    }
}
