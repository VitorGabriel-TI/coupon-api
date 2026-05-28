package com.example.coupon.adapter.in.web.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.Instant;

public record CreateCouponRequest(

        @NotBlank(message = "código é obrigatório")
        String code,

        @NotBlank(message = "descrição é obrigatória")
        String description,

        @NotNull(message = "discountValue é obrigatório")
        @Positive(message = "discountValue deve ser positivo")
        Double discountValue,

        @NotNull(message = "expirationDate é obrigatório")
        Instant expirationDate,

        boolean published
) {}
