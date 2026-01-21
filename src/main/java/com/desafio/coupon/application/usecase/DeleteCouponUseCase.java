package com.desafio.coupon.application.usecase;

import com.desafio.coupon.domain.entity.Coupon;
import com.desafio.coupon.domain.gateway.CouponGateway;

import java.util.UUID;

public class DeleteCouponUseCase {
    private final CouponGateway couponGateway;

    public DeleteCouponUseCase(CouponGateway couponGateway) {
        this.couponGateway = couponGateway;
    }

    public void execute(UUID id) {
        Coupon coupon = couponGateway.findById(id)
                .orElseThrow(() -> new com.desafio.coupon.domain.exception.CouponNotFoundException("Coupon not found"));
        
        coupon.delete();
        couponGateway.update(coupon);
    }
}
