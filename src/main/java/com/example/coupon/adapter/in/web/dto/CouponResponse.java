package com.example.coupon.adapter.in.web.dto;

import com.example.coupon.domain.model.CouponStatus;

import java.time.Instant;
import java.util.UUID;

public record CouponResponse(
        UUID id,
        String code,
        String description,
        double discountValue,
        Instant expirationDate,
        CouponStatus status,
        boolean published,
        boolean redeemed
) {}
