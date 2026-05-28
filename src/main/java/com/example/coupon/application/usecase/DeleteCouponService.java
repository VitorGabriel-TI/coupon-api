package com.example.coupon.application.usecase;

import com.example.coupon.application.port.in.DeleteCouponUseCase;
import com.example.coupon.application.port.out.LoadCouponPort;
import com.example.coupon.application.port.out.SaveCouponPort;
import com.example.coupon.domain.exception.CouponNotFoundException;
import com.example.coupon.domain.model.Coupon;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DeleteCouponService implements DeleteCouponUseCase {

    private final LoadCouponPort loadCouponPort;
    private final SaveCouponPort saveCouponPort;

    public DeleteCouponService(LoadCouponPort loadCouponPort, SaveCouponPort saveCouponPort) {
        this.loadCouponPort = loadCouponPort;
        this.saveCouponPort = saveCouponPort;
    }

    @Override
    public void execute(UUID id) {
        Coupon coupon = loadCouponPort.findById(id)
                .orElseThrow(() -> new CouponNotFoundException(
                        "Cupom com id '%s' not found.".formatted(id)
                ));

        coupon.delete(); // regra de dominío: alerta se já foi deletado

        saveCouponPort.save(coupon);
    }
}
