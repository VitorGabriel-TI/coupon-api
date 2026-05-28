package com.example.coupon.application.usecase;

import com.example.coupon.application.port.out.LoadCouponPort;
import com.example.coupon.application.port.out.SaveCouponPort;
import com.example.coupon.domain.exception.CouponAlreadyDeletedException;
import com.example.coupon.domain.exception.CouponNotFoundException;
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
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("DeleteCouponService")
class DeleteCouponServiceTest {

    @Mock
    private LoadCouponPort loadCouponPort;

    @Mock
    private SaveCouponPort saveCouponPort;

    private DeleteCouponService service;

    private static final Instant FUTURE = Instant.now().plus(30, ChronoUnit.DAYS);

    @BeforeEach
    void setUp() {
        service = new DeleteCouponService(loadCouponPort, saveCouponPort);
    }

    @Test
    @DisplayName("should soft delete an existing coupon")
    void shouldSoftDeleteCoupon() {
        var coupon = Coupon.create("ABC123", "desc", 1.0, FUTURE, false);
        when(loadCouponPort.findById(coupon.getId())).thenReturn(Optional.of(coupon));
        when(saveCouponPort.save(any())).thenAnswer(inv -> inv.getArgument(0));

        service.execute(coupon.getId());

        assertEquals(CouponStatus.DELETED, coupon.getStatus());
        verify(saveCouponPort, times(1)).save(coupon);
    }

    @Test
    @DisplayName("should throw when coupon is not found")
    void shouldThrowWhenNotFound() {
        var id = UUID.randomUUID();
        when(loadCouponPort.findById(id)).thenReturn(Optional.empty());

        assertThrows(CouponNotFoundException.class, () -> service.execute(id));
        verify(saveCouponPort, never()).save(any());
    }

    @Test
    @DisplayName("should throw when coupon is already deleted")
    void shouldThrowWhenAlreadyDeleted() {
        var coupon = Coupon.create("ABC123", "desc", 1.0, FUTURE, false);
        coupon.delete(); // pre-delete
        when(loadCouponPort.findById(coupon.getId())).thenReturn(Optional.of(coupon));

        assertThrows(CouponAlreadyDeletedException.class, () -> service.execute(coupon.getId()));
        verify(saveCouponPort, never()).save(any());
    }
}
