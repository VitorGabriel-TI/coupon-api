package com.example.coupon.domain.model;

import com.example.coupon.domain.exception.CouponAlreadyDeletedException;
import com.example.coupon.domain.exception.CouponExpiredExpirationDateException;

import java.time.Instant;
import java.util.UUID;

/**
 * Rich Domain Model for a Coupon.
 * Encapsulates all business rules related to coupon lifecycle.
 */
public class Coupon {

    private final UUID id;
    private final CouponCode code;
    private final String description;
    private final DiscountValue discountValue;
    private final Instant expirationDate;
    private CouponStatus status;
    private boolean published;
    private boolean redeemed;

    /**
     * Factory method para criar novo cupom (antes de persistir).
     */
    public static Coupon create(
            String rawCode,
            String description,
            double discountValue,
            Instant expirationDate,
            boolean published
    ) {
        validateExpirationDate(expirationDate);
        return new Coupon(
                UUID.randomUUID(),
                new CouponCode(rawCode),
                description,
                new DiscountValue(discountValue),
                expirationDate,
                published ? CouponStatus.ACTIVE : CouponStatus.INACTIVE,
                published,
                false
        );
    }

    /**
     * Construtor de reconstituição — usado pela camada de persistência
     * para reconstruir o objeto de domínio.
     */
    public Coupon(
            UUID id,
            CouponCode code,
            String description,
            DiscountValue discountValue,
            Instant expirationDate,
            CouponStatus status,
            boolean published,
            boolean redeemed
    ) {
        this.id = id;
        this.code = code;
        this.description = description;
        this.discountValue = discountValue;
        this.expirationDate = expirationDate;
        this.status = status;
        this.published = published;
        this.redeemed = redeemed;
    }

    /**
     * Realiza um soft delete do cupom.
     * Regras:
     * - Não é possível excluir um cupom que já foi excluído.
     */
    public void delete() {
        if (isDeleted()) {
            throw new CouponAlreadyDeletedException("Coupon com id '%s' já foi deletado.".formatted(id));
        }
        this.status = CouponStatus.DELETED;
    }

    public boolean isDeleted() {
        return CouponStatus.DELETED.equals(this.status);
    }

    private static void validateExpirationDate(Instant expirationDate) {
        if (expirationDate.isBefore(Instant.now())) {
            throw new CouponExpiredExpirationDateException(
                    "A data de expiração deve estar no futuro. Recebido: '%s'.".formatted(expirationDate)
            );
        }
    }

    // --- Acessores (somente leitura; sem setters para preservar o encapsulamento) ---

    public UUID getId() {
        return id;
    }

    public CouponCode getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public DiscountValue getDiscountValue() {
        return discountValue;
    }

    public Instant getExpirationDate() {
        return expirationDate;
    }

    public CouponStatus getStatus() {
        return status;
    }

    public boolean isPublished() {
        return published;
    }

    public boolean isRedeemed() {
        return redeemed;
    }
}
