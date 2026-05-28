package com.example.coupon.domain.model;

import com.example.coupon.domain.exception.InvalidCouponCodeException;

/**
 * Objeto de Valor que representa um código de cupom.
 * Regras:
 * - Apenas caracteres alfanuméricos (caracteres especiais são removidos)
 * - Exatamente 6 caracteres após a sanitização
 */
public final class CouponCode {

    private static final int REQUIRED_LENGTH = 6;
    private static final String ALPHANUMERIC_PATTERN = "[^a-zA-Z0-9]";

    private final String value;

    public CouponCode(String rawCode) {
        String sanitized = sanitize(rawCode);
        validate(sanitized);
        this.value = sanitized.toUpperCase();
    }

    private String sanitize(String raw) {
        if (raw == null) {
            throw new InvalidCouponCodeException("Coupon code não pode ser null.");
        }
        return raw.replaceAll(ALPHANUMERIC_PATTERN, "");
    }

    private void validate(String sanitized) {
        if (sanitized.length() != REQUIRED_LENGTH) {
            throw new InvalidCouponCodeException(
                    "O código do cupom deve possuir exatamente %d caracteres alfanuméricos após a sanitização. Recebido: '%s' (%d chars)."
                            .formatted(REQUIRED_LENGTH, sanitized, sanitized.length())
            );
        }
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CouponCode other)) return false;
        return value.equals(other.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }

    @Override
    public String toString() {
        return value;
    }
}
