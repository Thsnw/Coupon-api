package com.desafio.coupon.application.usecase;

import com.desafio.coupon.domain.entity.Coupon;
import com.desafio.coupon.domain.gateway.CouponGateway;

public class CreateCouponUseCase {
    private final CouponGateway couponGateway;

    public CreateCouponUseCase(CouponGateway couponGateway) {
        this.couponGateway = couponGateway;
    }

    public Coupon execute(Coupon coupon) {
        coupon.validateCreation();
        return couponGateway.save(coupon);
    }
}
