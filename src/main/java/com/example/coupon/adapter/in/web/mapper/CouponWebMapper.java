package com.example.coupon.adapter.in.web.mapper;

import com.example.coupon.adapter.in.web.dto.CouponResponse;
import com.example.coupon.application.port.in.CreateCouponUseCase;
import com.example.coupon.adapter.in.web.dto.CreateCouponRequest;
import com.example.coupon.domain.model.Coupon;
import org.springframework.stereotype.Component;

@Component
public class CouponWebMapper {

    public CreateCouponUseCase.Command toCommand(CreateCouponRequest request) {
        return new CreateCouponUseCase.Command(
                request.code(),
                request.description(),
                request.discountValue(),
                request.expirationDate(),
                request.published()
        );
    }

    public CouponResponse toResponse(Coupon coupon) {
        return new CouponResponse(
                coupon.getId(),
                coupon.getCode().getValue(),
                coupon.getDescription(),
                coupon.getDiscountValue().getValue(),
                coupon.getExpirationDate(),
                coupon.getStatus(),
                coupon.isPublished(),
                coupon.isRedeemed()
        );
    }
}
