package com.desafio.coupon.application.usecase;

import com.desafio.coupon.domain.entity.Coupon;
import com.desafio.coupon.domain.exception.CouponNotFoundException;
import com.desafio.coupon.domain.gateway.CouponGateway;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetCouponUseCaseTest {

    @Mock
    private CouponGateway couponGateway;

    @InjectMocks
    private GetCouponUseCase getCouponUseCase;

    @Test
    void execute_Success() {
        UUID id = UUID.randomUUID();
        Coupon coupon = new Coupon("COD123", "Description", new BigDecimal("10.0"), LocalDate.now().plusDays(1), true);
        coupon.setId(id);

        when(couponGateway.findById(id)).thenReturn(Optional.of(coupon));

        Coupon result = getCouponUseCase.execute(id);

        assertEquals(id, result.getId());
        assertEquals("COD123", result.getCode());
        verify(couponGateway).findById(id);
    }

    @Test
    void execute_NotFound() {
        UUID id = UUID.randomUUID();

        when(couponGateway.findById(id)).thenReturn(Optional.empty());

        assertThrows(CouponNotFoundException.class, () -> getCouponUseCase.execute(id));
        verify(couponGateway).findById(id);
    }
}
