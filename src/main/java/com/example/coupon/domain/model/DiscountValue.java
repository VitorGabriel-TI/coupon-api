package com.example.coupon.domain.model;

import com.example.coupon.domain.exception.InvalidDiscountValueException;

/**
 * Objeto de Valor que representa o valor de desconto de um cupom.
 * Regras:
 * - Valor mínimo: 0.5 (valor absoluto, independente de moeda)
 * - Sem limite máximo
 */
public final class DiscountValue {

    private static final double MINIMUM = 0.5;

    private final double value;

    public DiscountValue(double value) {
        validate(value);
        this.value = value;
    }

    private void validate(double value) {
        if (value < MINIMUM) {
            throw new InvalidDiscountValueException(
                    "O valor do desconto deve ser no mínimo 0.5 %.1f. Recebido: %.2f.".formatted(MINIMUM, value)
            );
        }
    }

    public double getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DiscountValue other)) return false;
        return Double.compare(value, other.value) == 0;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
