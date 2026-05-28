package com.example.coupon.application.port.out;

import com.example.coupon.domain.model.Coupon;

import java.util.Optional;
import java.util.UUID;

public interface LoadCouponPort {
    Optional<Coupon> findById(UUID id);
}
