package com.example.coupon.domain;

import com.example.coupon.domain.exception.CouponAlreadyDeletedException;
import com.example.coupon.domain.exception.CouponExpiredExpirationDateException;
import com.example.coupon.domain.model.Coupon;
import com.example.coupon.domain.model.CouponStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Coupon Domain Model")
class CouponTest {

    private static final Instant FUTURE = Instant.now().plus(30, ChronoUnit.DAYS);
    private static final Instant PAST = Instant.now().minus(1, ChronoUnit.DAYS);

    @Test
    @DisplayName("should create coupon with valid data")
    void shouldCreateCoupon() {
        var coupon = Coupon.create("ABC123", "Test coupon", 1.0, FUTURE, false);

        assertNotNull(coupon.getId());
        assertEquals("ABC123", coupon.getCode().getValue());
        assertEquals("Test coupon", coupon.getDescription());
        assertEquals(1.0, coupon.getDiscountValue().getValue());
        assertEquals(FUTURE, coupon.getExpirationDate());
        assertFalse(coupon.isRedeemed());
    }

    @Test
    @DisplayName("should create coupon with INACTIVE status when not published")
    void shouldCreateAsInactiveWhenNotPublished() {
        var coupon = Coupon.create("ABC123", "desc", 1.0, FUTURE, false);
        assertEquals(CouponStatus.INACTIVE, coupon.getStatus());
        assertFalse(coupon.isPublished());
    }

    @Test
    @DisplayName("should create coupon with ACTIVE status when published")
    void shouldCreateAsActiveWhenPublished() {
        var coupon = Coupon.create("ABC123", "desc", 1.0, FUTURE, true);
        assertEquals(CouponStatus.ACTIVE, coupon.getStatus());
        assertTrue(coupon.isPublished());
    }

    @Test
    @DisplayName("should throw when expiration date is in the past")
    void shouldThrowWhenExpirationDateIsInThePast() {
        assertThrows(CouponExpiredExpirationDateException.class,
                () -> Coupon.create("ABC123", "desc", 1.0, PAST, false));
    }

    @Test
    @DisplayName("should soft delete coupon changing status to DELETED")
    void shouldSoftDeleteCoupon() {
        var coupon = Coupon.create("ABC123", "desc", 1.0, FUTURE, false);
        coupon.delete();
        assertEquals(CouponStatus.DELETED, coupon.getStatus());
        assertTrue(coupon.isDeleted());
    }

    @Test
    @DisplayName("should throw when trying to delete an already deleted coupon")
    void shouldThrowWhenDeletingAlreadyDeleted() {
        var coupon = Coupon.create("ABC123", "desc", 1.0, FUTURE, false);
        coupon.delete();
        assertThrows(CouponAlreadyDeletedException.class, coupon::delete);
    }

    @Test
    @DisplayName("should strip special characters from code during creation")
    void shouldSanitizeCodeOnCreation() {
        // "AB-C1@23" → strip "-" and "@" → "ABC123" (6 chars) ✓
        var coupon = Coupon.create("AB-C1@23", "desc", 1.0, FUTURE, false);
        assertEquals("ABC123", coupon.getCode().getValue());
    }
}
