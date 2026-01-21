package com.desafio.coupon.config;

import com.desafio.coupon.application.usecase.CreateCouponUseCase;
import com.desafio.coupon.application.usecase.DeleteCouponUseCase;
import com.desafio.coupon.application.usecase.GetCouponUseCase;
import com.desafio.coupon.domain.gateway.CouponGateway;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CouponConfig {

    @Bean
    public CreateCouponUseCase createCouponUseCase(CouponGateway couponGateway) {
        return new CreateCouponUseCase(couponGateway);
    }

    @Bean
    public DeleteCouponUseCase deleteCouponUseCase(CouponGateway couponGateway) {
        return new DeleteCouponUseCase(couponGateway);
    }

    @Bean
    public GetCouponUseCase getCouponUseCase(CouponGateway couponGateway) {
        return new GetCouponUseCase(couponGateway);
    }
}
