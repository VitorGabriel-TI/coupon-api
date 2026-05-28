package com.example.coupon.application.usecase;

import com.example.coupon.application.port.out.LoadCouponPort;
import com.example.coupon.domain.exception.CouponNotFoundException;
import com.example.coupon.domain.model.Coupon;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("GetCouponService")
class GetCouponServiceTest {

    @Mock
    private LoadCouponPort loadCouponPort;

    private GetCouponService service;

    private static final Instant FUTURE = Instant.now().plus(30, ChronoUnit.DAYS);

    @BeforeEach
    void setUp() {
        service = new GetCouponService(loadCouponPort);
    }

    @Test
    @DisplayName("should return coupon when found")
    void shouldReturnCoupon() {
        var coupon = Coupon.create("ABC123", "desc", 1.0, FUTURE, false);
        when(loadCouponPort.findById(coupon.getId())).thenReturn(Optional.of(coupon));

        var result = service.execute(coupon.getId());

        assertEquals(coupon.getId(), result.getId());
        verify(loadCouponPort, times(1)).findById(coupon.getId());
    }

    @Test
    @DisplayName("should throw when coupon is not found")
    void shouldThrowWhenNotFound() {
        var id = UUID.randomUUID();
        when(loadCouponPort.findById(id)).thenReturn(Optional.empty());

        assertThrows(CouponNotFoundException.class, () -> service.execute(id));
    }
}
