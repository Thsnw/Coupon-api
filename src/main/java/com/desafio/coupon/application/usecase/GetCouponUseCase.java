package com.desafio.coupon.application.usecase;

import com.desafio.coupon.domain.entity.Coupon;
import com.desafio.coupon.domain.gateway.CouponGateway;
import com.desafio.coupon.domain.exception.CouponNotFoundException;

import java.util.UUID;

public class GetCouponUseCase {
    private final CouponGateway couponGateway;

    public GetCouponUseCase(CouponGateway couponGateway) {
        this.couponGateway = couponGateway;
    }

    public Coupon execute(UUID id) {
        return couponGateway.findById(id)
                .orElseThrow(() -> new CouponNotFoundException("Coupon not found"));
    }
}
