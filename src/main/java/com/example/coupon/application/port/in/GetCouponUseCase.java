package com.example.coupon.application.port.in;

import com.example.coupon.domain.model.Coupon;

import java.util.UUID;

public interface GetCouponUseCase {
    Coupon execute(UUID id);
}
