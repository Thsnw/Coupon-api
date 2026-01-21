package com.desafio.coupon.infra.persistence.repository;

import com.desafio.coupon.infra.persistence.entity.CouponEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface JpaCouponRepository extends JpaRepository<CouponEntity, UUID> {
    
}
