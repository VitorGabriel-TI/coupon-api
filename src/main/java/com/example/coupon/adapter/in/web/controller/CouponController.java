package com.example.coupon.adapter.in.web.controller;

import com.example.coupon.adapter.in.web.dto.CouponResponse;
import com.example.coupon.adapter.in.web.dto.CreateCouponRequest;
import com.example.coupon.adapter.in.web.mapper.CouponWebMapper;
import com.example.coupon.application.port.in.CreateCouponUseCase;
import com.example.coupon.application.port.in.DeleteCouponUseCase;
import com.example.coupon.application.port.in.GetCouponUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/coupon")
@Tag(name = "Coupon", description = "Endpoints de gerenciamento de cupons")
public class CouponController {

    private final CreateCouponUseCase createCouponUseCase;
    private final GetCouponUseCase getCouponUseCase;
    private final DeleteCouponUseCase deleteCouponUseCase;
    private final CouponWebMapper mapper;

    public CouponController(
            CreateCouponUseCase createCouponUseCase,
            GetCouponUseCase getCouponUseCase,
            DeleteCouponUseCase deleteCouponUseCase,
            CouponWebMapper mapper
    ) {
        this.createCouponUseCase = createCouponUseCase;
        this.getCouponUseCase = getCouponUseCase;
        this.deleteCouponUseCase = deleteCouponUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Criar novo cupom")
    public CouponResponse create(@RequestBody @Valid CreateCouponRequest request) {
        var command = mapper.toCommand(request);
        var coupon = createCouponUseCase.execute(command);
        return mapper.toResponse(coupon);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Get coupon por ID")
    public CouponResponse getById(@PathVariable UUID id) {
        var coupon = getCouponUseCase.execute(id);
        return mapper.toResponse(coupon);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Soft delete coupon por ID")
    public void delete(@PathVariable UUID id) {
        deleteCouponUseCase.execute(id);
    }
}
