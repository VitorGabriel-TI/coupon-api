package com.example.coupon.domain.exception;

public class CouponExpiredExpirationDateException extends DomainException {
    public CouponExpiredExpirationDateException(String message) {
        super(message);
    }
}
