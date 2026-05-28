package com.example.coupon.application.port.in;

import java.util.UUID;

public interface DeleteCouponUseCase {
    void execute(UUID id);
}
