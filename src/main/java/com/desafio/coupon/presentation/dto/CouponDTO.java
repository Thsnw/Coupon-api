package com.desafio.coupon.presentation.dto;

import com.desafio.coupon.domain.entity.Coupon;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CouponDTO {
    private UUID id;
    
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

    // New fields
    private String status;
    private boolean published;
    private boolean redeemed;

    public Coupon toDomain() {
        // When creating from DTO, we might not have status/redeemed, default to constructor logic
        return new Coupon(this.code, this.description, this.discountValue, this.expirationDate, this.published);
    }

    public static CouponDTO fromDomain(Coupon coupon) {
        return CouponDTO.builder()
                .id(coupon.getId())
                .code(coupon.getCode())
                .description(coupon.getDescription())
                .discountValue(coupon.getDiscountValue())
                .expirationDate(coupon.getExpirationDate())
                .status(coupon.getStatus().name())
                .published(coupon.isPublished())
                .redeemed(coupon.isRedeemed())
                .build();
    }
}
