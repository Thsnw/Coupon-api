package com.desafio.coupon.domain.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class Coupon {
    private UUID id;
    private String code;
    private String description;
    private BigDecimal discountValue;
    private LocalDate expirationDate;
    private Status status;
    private boolean published;
    private boolean redeemed;

    public enum Status {
        ACTIVE,
        INACTIVE,
        DELETED
    }

    public Coupon(UUID id, String code, String description, BigDecimal discountValue, LocalDate expirationDate, Status status, boolean published, boolean redeemed) {
        this.id = id;
        this.description = description;
        this.discountValue = discountValue;
        this.expirationDate = expirationDate;
        this.status = status;
        this.published = published;
        this.redeemed = redeemed;
        setCode(code);
    }

    // Constructor for creation (without ID)
    public Coupon(String code, String description, BigDecimal discountValue, LocalDate expirationDate, boolean published) {
        this.id = null;
        this.description = description;
        this.discountValue = discountValue;
        this.expirationDate = expirationDate;
        this.status = Status.ACTIVE;
        this.published = published;
        this.redeemed = false;
        setCode(code);
    }

    // Getters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getCode() { return code; }
    public String getDescription() { return description; }
    public BigDecimal getDiscountValue() { return discountValue; }
    public LocalDate getExpirationDate() { return expirationDate; }
    public Status getStatus() { return status; }
    public boolean isPublished() { return published; }
    public boolean isRedeemed() { return redeemed; }

    private void setCode(String code) {
        if (code == null) throw new IllegalArgumentException("Code cannot be null");
        String sanitized = code.replaceAll("[^a-zA-Z0-9]", "");
        if (sanitized.length() != 6) {
            throw new IllegalArgumentException("Coupon code must be exactly 6 alphanumeric characters");
        }
        this.code = sanitized;
    }

    // Business Logic
    public void delete() {
        if (this.status == Status.DELETED) {
            throw new IllegalStateException("Coupon is already deleted");
        }
        this.status = Status.DELETED;
    }

    public void validateCreation() {
        if (this.expirationDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Expiration date cannot be in the past");
        }
        if (this.discountValue != null && this.discountValue.compareTo(new BigDecimal("0.5")) < 0) {
            throw new IllegalArgumentException("Discount value must be at least 0.5");
        }
    }
}
