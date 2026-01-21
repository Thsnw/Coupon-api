package com.desafio.coupon.infra.persistence.mapper;

import com.desafio.coupon.domain.entity.Coupon;
import com.desafio.coupon.infra.persistence.entity.CouponEntity;
import org.springframework.stereotype.Component;

@Component
public class CouponMapper {

    public CouponEntity toEntity(Coupon coupon) {
        return new CouponEntity(
                coupon.getId(),
                coupon.getCode(),
                coupon.getDescription(),
                coupon.getDiscountValue(),
                coupon.getExpirationDate(),
                coupon.getStatus().name(),
                coupon.isPublished(),
                coupon.isRedeemed()
        );
    }

    public Coupon toDomain(CouponEntity entity) {
        return new Coupon(
                entity.getId(),
                entity.getCode(),
                entity.getDescription(),
                entity.getDiscountValue(),
                entity.getExpirationDate(),
                Coupon.Status.valueOf(entity.getStatus()),
                entity.isPublished(),
                entity.isRedeemed()
        );
    }
}
