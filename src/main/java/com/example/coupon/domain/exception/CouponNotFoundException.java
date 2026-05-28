package com.example.coupon.domain.exception;

public class CouponNotFoundException extends DomainException {
    public CouponNotFoundException(String message) {
        super(message);
    }
}
