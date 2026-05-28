package com.example.coupon.application.usecase;

import com.example.coupon.application.port.in.CreateCouponUseCase;
import com.example.coupon.application.port.out.SaveCouponPort;
import com.example.coupon.domain.exception.CouponExpiredExpirationDateException;
import com.example.coupon.domain.exception.InvalidCouponCodeException;
import com.example.coupon.domain.exception.InvalidDiscountValueException;
import com.example.coupon.domain.model.Coupon;
import com.example.coupon.domain.model.CouponStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CreateCouponService")
class CreateCouponServiceTest {

    @Mock
    private SaveCouponPort saveCouponPort;

    private CreateCouponService service;

    private static final Instant FUTURE = Instant.now().plus(30, ChronoUnit.DAYS);
    private static final Instant PAST = Instant.now().minus(1, ChronoUnit.DAYS);

    @BeforeEach
    void setUp() {
        service = new CreateCouponService(saveCouponPort);
        when(saveCouponPort.save(any(Coupon.class))).thenAnswer(inv -> inv.getArgument(0));
    }

    @Test
    @DisplayName("should create and persist a valid coupon")
    void shouldCreateValidCoupon() {
        var command = new CreateCouponUseCase.Command("ABC123", "desc", 1.0, FUTURE, false);

        var result = service.execute(command);

        assertNotNull(result.getId());
        assertEquals("ABC123", result.getCode().getValue());
        verify(saveCouponPort, times(1)).save(any(Coupon.class));
    }

    @Test
    @DisplayName("should remove special chars from code before saving")
    void shouldSanitizeCode() {
        var command = new CreateCouponUseCase.Command("AB-C1@23", "desc", 1.0, FUTURE, false);

        var result = service.execute(command);

        assertEquals("ABC123", result.getCode().getValue());
        verify(saveCouponPort).save(any(Coupon.class));
    }

    @Test
    @DisplayName("should create coupon as published with ACTIVE status")
    void shouldCreateAsPublished() {
        var command = new CreateCouponUseCase.Command("ABC123", "desc", 1.0, FUTURE, true);

        var result = service.execute(command);

        assertTrue(result.isPublished());
        assertEquals(CouponStatus.ACTIVE, result.getStatus());
    }
}
