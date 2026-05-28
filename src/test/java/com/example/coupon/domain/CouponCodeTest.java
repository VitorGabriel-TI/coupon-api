package com.example.coupon.domain;

import com.example.coupon.domain.exception.InvalidCouponCodeException;
import com.example.coupon.domain.model.CouponCode;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("CouponCode Value Object")
class CouponCodeTest {

    @Test
    @DisplayName("should create valid code from alphanumeric input")
    void shouldCreateValidCode() {
        var code = new CouponCode("ABC123");
        assertEquals("ABC123", code.getValue());
    }

    @Test
    @DisplayName("should strip special characters and keep 6 alphanumeric chars")
    void shouldStripSpecialCharacters() {
        var code = new CouponCode("AB-C1@23");
        assertEquals("ABC123", code.getValue());
    }

    @Test
    @DisplayName("should convert code to uppercase")
    void shouldConvertToUppercase() {
        var code = new CouponCode("abc123");
        assertEquals("ABC123", code.getValue());
    }

    @Test
    @DisplayName("should throw when code has fewer than 6 alphanumeric chars after sanitization")
    void shouldThrowWhenTooShort() {
        assertThrows(InvalidCouponCodeException.class, () -> new CouponCode("AB@1"));
    }

    @Test
    @DisplayName("should throw when code has more than 6 alphanumeric chars after sanitization")
    void shouldThrowWhenTooLong() {
        assertThrows(InvalidCouponCodeException.class, () -> new CouponCode("ABC1234"));
    }

    @Test
    @DisplayName("should throw when code is null")
    void shouldThrowWhenNull() {
        assertThrows(InvalidCouponCodeException.class, () -> new CouponCode(null));
    }

    @Test
    @DisplayName("should throw when code is only special characters")
    void shouldThrowWhenOnlySpecialChars() {
        assertThrows(InvalidCouponCodeException.class, () -> new CouponCode("---@@@"));
    }

    @Test
    @DisplayName("should be equal when values are the same")
    void shouldBeEqualWhenSameValue() {
        var code1 = new CouponCode("ABC123");
        var code2 = new CouponCode("abc123");
        assertEquals(code1, code2);
    }
}
