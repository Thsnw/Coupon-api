package com.desafio.coupon.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "coupons")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 6)
    @Size(min = 6, max = 6)
    private String code;

    @Column(nullable = false)
    @NotNull
    private String description;

    @Column(nullable = false)
    @NotNull
    @DecimalMin(value = "0.5")
    private BigDecimal discountValue;

    @Column(nullable = false)
    @NotNull
    // @Future // We will handle this in service validation to handle 'today' edge cases if necessary, or keep standard validation
    private LocalDate expirationDate;

    @Column(nullable = false)
    private boolean active = true;
}
