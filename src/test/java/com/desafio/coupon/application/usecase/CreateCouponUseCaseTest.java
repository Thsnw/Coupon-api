package com.desafio.coupon.application.usecase;

import com.desafio.coupon.domain.entity.Coupon;
import com.desafio.coupon.domain.gateway.CouponGateway;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateCouponUseCaseTest {

    @Mock
    private CouponGateway couponGateway;

    @InjectMocks
    private CreateCouponUseCase createCouponUseCase;

    @Test
    void execute_Success() {
        Coupon input = new Coupon("ABC123", "Test", new BigDecimal("10.0"), LocalDate.now().plusDays(1), true);
        
        when(couponGateway.save(any(Coupon.class))).thenAnswer(i -> {
            Coupon c = (Coupon) i.getArguments()[0];
            c.setId(UUID.randomUUID());
            return c;
        });

        Coupon result = createCouponUseCase.execute(input);

        assertNotNull(result.getId());
        assertEquals("ABC123", result.getCode());
        verify(couponGateway).save(any(Coupon.class));
    }

    @Test
    void execute_SanitizeCode_Success() {
        Coupon input = new Coupon("A@B#C$1%2^3", "Test", new BigDecimal("10.0"), LocalDate.now().plusDays(1), true);

        when(couponGateway.save(any(Coupon.class))).thenReturn(input); 

        Coupon result = createCouponUseCase.execute(input);

        assertEquals("ABC123", result.getCode());
    }

    @Test
    void execute_FailPastDate() {
        Coupon input = new Coupon("ABC123", "Test", new BigDecimal("10.0"), LocalDate.now().minusDays(1), true);

        assertThrows(IllegalArgumentException.class, () -> createCouponUseCase.execute(input));
        verify(couponGateway, never()).save(any());
    }

    @Test
    void execute_FailInvalidLength() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Coupon("SHORT", "Test", new BigDecimal("10.0"), LocalDate.now().plusDays(1), true)
        );
        verify(couponGateway, never()).save(any());
    }
}
