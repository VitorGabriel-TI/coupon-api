package com.example.coupon.domain;

import com.example.coupon.domain.exception.InvalidDiscountValueException;
import com.example.coupon.domain.model.DiscountValue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("DiscountValue Value Object")
class DiscountValueTest {

    @Test
    @DisplayName("should create valid discount value at minimum (0.5)")
    void shouldCreateAtMinimum() {
        var discount = new DiscountValue(0.5);
        assertEquals(0.5, discount.getValue());
    }

    @Test
    @DisplayName("should create valid discount value above minimum")
    void shouldCreateAboveMinimum() {
        var discount = new DiscountValue(10.0);
        assertEquals(10.0, discount.getValue());
    }

    @Test
    @DisplayName("should throw when discount value is below minimum (0.5)")
    void shouldThrowWhenBelowMinimum() {
        assertThrows(InvalidDiscountValueException.class, () -> new DiscountValue(0.49));
    }

    @Test
    @DisplayName("should throw when discount value is zero")
    void shouldThrowWhenZero() {
        assertThrows(InvalidDiscountValueException.class, () -> new DiscountValue(0.0));
    }

    @Test
    @DisplayName("should throw when discount value is negative")
    void shouldThrowWhenNegative() {
        assertThrows(InvalidDiscountValueException.class, () -> new DiscountValue(-1.0));
    }

    @Test
    @DisplayName("should be equal when values are the same")
    void shouldBeEqual() {
        assertEquals(new DiscountValue(1.0), new DiscountValue(1.0));
    }
}
