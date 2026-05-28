package com.example.coupon.application.port.in;

import com.example.coupon.domain.model.Coupon;

import java.time.Instant;

public interface CreateCouponUseCase {

    record Command(
            String code,
            String description,
            double discountValue,
            Instant expirationDate,
            boolean published
    ) {}

    Coupon execute(Command command);
}
