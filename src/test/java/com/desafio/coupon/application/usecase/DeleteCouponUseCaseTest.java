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
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeleteCouponUseCaseTest {

    @Mock
    private CouponGateway couponGateway;

    @InjectMocks
    private DeleteCouponUseCase deleteCouponUseCase;

    @Test
    void execute_Success() {
        UUID id = UUID.randomUUID();
        Coupon coupon = new Coupon("ABC123", "Test", new BigDecimal("10.0"), LocalDate.now().plusDays(1), true);
        coupon.setId(id);

        when(couponGateway.findById(id)).thenReturn(Optional.of(coupon));

        deleteCouponUseCase.execute(id);

        assertEquals(Coupon.Status.DELETED, coupon.getStatus());
        verify(couponGateway).update(coupon);
    }

    @Test
    void execute_FailNotFound() {
        UUID id = UUID.randomUUID();
        when(couponGateway.findById(id)).thenReturn(Optional.empty());

        assertThrows(com.desafio.coupon.domain.exception.CouponNotFoundException.class, () -> deleteCouponUseCase.execute(id));
        verify(couponGateway, never()).update(any());
    }

    @Test
    void execute_FailAlreadyDeleted() {
        UUID id = UUID.randomUUID();
        Coupon coupon = new Coupon("ABC123", "Test", new BigDecimal("10.0"), LocalDate.now().plusDays(1), true);
        coupon.setId(id);
        coupon.delete(); // Already deleted

        when(couponGateway.findById(id)).thenReturn(Optional.of(coupon));

        assertThrows(IllegalStateException.class, () -> deleteCouponUseCase.execute(id));
        verify(couponGateway, never()).update(coupon);
    }
}
