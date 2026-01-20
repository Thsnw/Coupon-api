package com.desafio.coupon.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CouponDTO {
    private Long id;
    
    @NotNull
    private String code;
    
    @NotNull
    private String description;
    
    @NotNull
    @DecimalMin(value = "0.5")
    private BigDecimal discountValue;
    
    @NotNull
    @Future(message = "Expiration date must be in the future")
    private LocalDate expirationDate;
}
