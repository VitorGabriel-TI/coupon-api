package com.example.coupon.application.usecase;

import com.example.coupon.application.port.in.GetCouponUseCase;
import com.example.coupon.application.port.out.LoadCouponPort;
import com.example.coupon.domain.exception.CouponNotFoundException;
import com.example.coupon.domain.model.Coupon;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GetCouponService implements GetCouponUseCase {

    private final LoadCouponPort loadCouponPort;

    public GetCouponService(LoadCouponPort loadCouponPort) {
        this.loadCouponPort = loadCouponPort;
    }

    @Override
    public Coupon execute(UUID id) {
        return loadCouponPort.findById(id)
                .orElseThrow(() -> new CouponNotFoundException(
                        "Coupon with id '%s' not found.".formatted(id)
                ));
    }
}
