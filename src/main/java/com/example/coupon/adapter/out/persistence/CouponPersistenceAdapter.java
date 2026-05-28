package com.example.coupon.adapter.out.persistence;

import com.example.coupon.adapter.out.persistence.entity.CouponJpaEntity;
import com.example.coupon.adapter.out.persistence.mapper.CouponPersistenceMapper;
import com.example.coupon.adapter.out.persistence.repository.CouponJpaRepository;
import com.example.coupon.application.port.out.LoadCouponPort;
import com.example.coupon.application.port.out.SaveCouponPort;
import com.example.coupon.domain.model.Coupon;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class CouponPersistenceAdapter implements SaveCouponPort, LoadCouponPort {

    private final CouponJpaRepository repository;
    private final CouponPersistenceMapper mapper;

    public CouponPersistenceAdapter(CouponJpaRepository repository, CouponPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Coupon save(Coupon coupon) {
        CouponJpaEntity entity = mapper.toJpaEntity(coupon);
        CouponJpaEntity saved = repository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Coupon> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }
}
