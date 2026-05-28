package com.example.coupon.application.port.out;

import com.example.coupon.domain.model.Coupon;

public interface SaveCouponPort {
    Coupon save(Coupon coupon);
}
