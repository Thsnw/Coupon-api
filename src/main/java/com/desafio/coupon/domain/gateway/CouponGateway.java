package com.desafio.coupon.domain.gateway;

import com.desafio.coupon.domain.entity.Coupon;
import java.util.Optional;
import java.util.UUID;

public interface CouponGateway {
    Coupon save(Coupon coupon);
    Coupon update(Coupon coupon);
    Optional<Coupon> findById(UUID id);
}
