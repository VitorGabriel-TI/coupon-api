package com.example.coupon.application.usecase;

import com.example.coupon.application.port.in.CreateCouponUseCase;
import com.example.coupon.application.port.out.SaveCouponPort;
import com.example.coupon.domain.model.Coupon;
import org.springframework.stereotype.Service;

@Service
public class CreateCouponService implements CreateCouponUseCase {

    private final SaveCouponPort saveCouponPort;

    public CreateCouponService(SaveCouponPort saveCouponPort) {
        this.saveCouponPort = saveCouponPort;
    }

    @Override
    public Coupon execute(Command command) {
        Coupon coupon = Coupon.create(
                command.code(),
                command.description(),
                command.discountValue(),
                command.expirationDate(),
                command.published()
        );
        return saveCouponPort.save(coupon);
    }
}
