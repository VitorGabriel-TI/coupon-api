package com.example.coupon.adapter.out.persistence.mapper;

import com.example.coupon.adapter.out.persistence.entity.CouponJpaEntity;
import com.example.coupon.domain.model.Coupon;
import com.example.coupon.domain.model.CouponCode;
import com.example.coupon.domain.model.DiscountValue;
import org.springframework.stereotype.Component;

@Component
public class CouponPersistenceMapper {

    public CouponJpaEntity toJpaEntity(Coupon coupon) {
        return new CouponJpaEntity(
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

    public Coupon toDomain(CouponJpaEntity entity) {
        return new Coupon(
                entity.getId(),
                new CouponCode(entity.getCode()),
                entity.getDescription(),
                new DiscountValue(entity.getDiscountValue()),
                entity.getExpirationDate(),
                entity.getStatus(),
                entity.isPublished(),
                entity.isRedeemed()
        );
    }
}
