package com.desafio.coupon.presentation.controller;

import com.desafio.coupon.application.usecase.CreateCouponUseCase;
import com.desafio.coupon.application.usecase.DeleteCouponUseCase;
import com.desafio.coupon.application.usecase.GetCouponUseCase;
import com.desafio.coupon.domain.entity.Coupon;
import com.desafio.coupon.presentation.dto.CouponDTO;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/coupon")
@RequiredArgsConstructor
public class CouponController {

    private final CreateCouponUseCase createCouponUseCase;
    private final DeleteCouponUseCase deleteCouponUseCase;
    private final GetCouponUseCase getCouponUseCase;

    @PostMapping
    public ResponseEntity<CouponDTO> createCoupon(@Valid @RequestBody CouponDTO couponDTO) {
        Coupon domainCoupon = couponDTO.toDomain();
        Coupon savedCoupon = createCouponUseCase.execute(domainCoupon);
        return new ResponseEntity<>(CouponDTO.fromDomain(savedCoupon), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CouponDTO> getCoupon(@PathVariable UUID id) {
        Coupon coupon = getCouponUseCase.execute(id);
        return ResponseEntity.ok(CouponDTO.fromDomain(coupon));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCoupon(@PathVariable UUID id) {
        deleteCouponUseCase.execute(id);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    @ExceptionHandler(com.desafio.coupon.domain.exception.CouponNotFoundException.class)
    public ResponseEntity<String> handleEntityNotFound(com.desafio.coupon.domain.exception.CouponNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
    
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<String> handleIllegalState(IllegalStateException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
}
