package com.desafio.coupon.infra.persistence.repository;

import com.desafio.coupon.domain.entity.Coupon;
import com.desafio.coupon.domain.gateway.CouponGateway;
import com.desafio.coupon.infra.persistence.entity.CouponEntity;
import com.desafio.coupon.infra.persistence.mapper.CouponMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CouponRepositoryGateway implements CouponGateway {

    private final JpaCouponRepository jpaCouponRepository;
    private final CouponMapper couponMapper;

    @Override
    public Coupon save(Coupon coupon) {
        CouponEntity entity = couponMapper.toEntity(coupon);
        CouponEntity saved = jpaCouponRepository.save(entity);
        return couponMapper.toDomain(saved);
    }

    @Override
    public Coupon update(Coupon coupon) {
        return save(coupon);
    }

    @Override
    public Optional<Coupon> findById(UUID id) {
        return jpaCouponRepository.findById(id)
                .map(couponMapper::toDomain);
    }
}
