package com.desafio.coupon.service;

import com.desafio.coupon.domain.Coupon;
import com.desafio.coupon.dto.CouponDTO;
import com.desafio.coupon.repository.CouponRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CouponServiceTest {

    @Mock
    private CouponRepository couponRepository;

    @InjectMocks
    private CouponService couponService;

    @Test
    void createCoupon_Success() {
        CouponDTO input = CouponDTO.builder()
                .code("ABC123")
                .description("Test Coupon")
                .discountValue(new BigDecimal("10.0"))
                .expirationDate(LocalDate.now().plusDays(1))
                .build();

        Coupon savedCoupon = Coupon.builder()
                .id(1L)
                .code("ABC123")
                .description("Test Coupon")
                .discountValue(new BigDecimal("10.0"))
                .expirationDate(LocalDate.now().plusDays(1))
                .active(true)
                .build();

        when(couponRepository.save(any(Coupon.class))).thenReturn(savedCoupon);

        CouponDTO result = couponService.createCoupon(input);

        assertNotNull(result);
        assertEquals("ABC123", result.getCode());
        verify(couponRepository).save(any(Coupon.class));
    }

    @Test
    void createCoupon_SanitizeCode_Success() {
        CouponDTO input = CouponDTO.builder()
                .code("A@B#C$1%2^3") // Should become ABC123
                .description("Test Coupon")
                .discountValue(new BigDecimal("10.0"))
                .expirationDate(LocalDate.now().plusDays(1))
                .build();

        Coupon savedCoupon = Coupon.builder()
                .id(1L)
                .code("ABC123")
                .description("Test Coupon")
                .discountValue(new BigDecimal("10.0"))
                .expirationDate(LocalDate.now().plusDays(1))
                .active(true)
                .build();

        when(couponRepository.save(any(Coupon.class))).thenReturn(savedCoupon);

        CouponDTO result = couponService.createCoupon(input);

        assertNotNull(result);
        assertEquals("ABC123", result.getCode());
    }

    @Test
    void createCoupon_FailPastDate() {
        CouponDTO input = CouponDTO.builder()
                .code("ABC123")
                .description("Test Coupon")
                .discountValue(new BigDecimal("10.0"))
                .expirationDate(LocalDate.now().minusDays(1))
                .build();

        assertThrows(IllegalArgumentException.class, () -> couponService.createCoupon(input));
        verify(couponRepository, never()).save(any());
    }

    @Test
    void createCoupon_FailInvalidLength() {
        CouponDTO input = CouponDTO.builder()
                .code("SHORT")
                .description("Test Coupon")
                .discountValue(new BigDecimal("10.0"))
                .expirationDate(LocalDate.now().plusDays(1))
                .build();

        assertThrows(IllegalArgumentException.class, () -> couponService.createCoupon(input));
        verify(couponRepository, never()).save(any());
    }

    @Test
    void deleteCoupon_Success() {
        Coupon coupon = Coupon.builder()
                .id(1L)
                .active(true)
                .build();

        when(couponRepository.findByIdAndActiveTrue(1L)).thenReturn(Optional.of(coupon));

        couponService.deleteCoupon(1L);

        assertFalse(coupon.isActive());
        verify(couponRepository).save(coupon);
    }

    @Test
    void deleteCoupon_FailNotFound() {
        when(couponRepository.findByIdAndActiveTrue(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> couponService.deleteCoupon(1L));
        verify(couponRepository, never()).save(any());
    }
}
