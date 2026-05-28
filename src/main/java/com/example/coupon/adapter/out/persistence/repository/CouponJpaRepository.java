package com.example.coupon.adapter.out.persistence.repository;

import com.example.coupon.adapter.out.persistence.entity.CouponJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CouponJpaRepository extends JpaRepository<CouponJpaEntity, UUID> {
}
