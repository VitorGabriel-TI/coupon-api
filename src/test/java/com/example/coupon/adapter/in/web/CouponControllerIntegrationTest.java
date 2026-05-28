package com.example.coupon.adapter.in.web;

import com.example.coupon.adapter.in.web.dto.CreateCouponRequest;
import com.example.coupon.adapter.out.persistence.repository.CouponJpaRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@DisplayName("CouponController Integration Tests")
class CouponControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private CouponJpaRepository repository;

    private static final Instant FUTURE = Instant.now().plus(30, ChronoUnit.DAYS);
    private static final Instant PAST   = Instant.now().minus(1, ChronoUnit.DAYS);

    @BeforeEach
    void cleanUp() {
        repository.deleteAll();
    }

    // ---- POST /coupon ----

    @Test
    @DisplayName("POST /coupon - deve retornar 201 with valid payload")
    void shouldCreateCoupon() throws Exception {
        var request = new CreateCouponRequest("ABC123", "A great discount", 1.0, FUTURE, false);

        mockMvc.perform(post("/coupon")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.code").value("ABC123"))
                .andExpect(jsonPath("$.discountValue").value(1.0))
                .andExpect(jsonPath("$.status").value("INACTIVE"))
                .andExpect(jsonPath("$.published").value(false))
                .andExpect(jsonPath("$.redeemed").value(false));
    }

    @Test
    @DisplayName("POST /coupon - should strip special chars and keep 6 alphanumeric chars")
    void shouldStripSpecialCharsFromCode() throws Exception {
        var request = new CreateCouponRequest("AB-C1@23", "desc", 1.0, FUTURE, false);

        mockMvc.perform(post("/coupon")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value("ABC123"));
    }

    @Test
    @DisplayName("POST /coupon - should create as ACTIVE when published=true")
    void shouldCreateAsActiveWhenPublished() throws Exception {
        var request = new CreateCouponRequest("ABC123", "desc", 1.0, FUTURE, true);

        mockMvc.perform(post("/coupon")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("ACTIVE"))
                .andExpect(jsonPath("$.published").value(true));
    }

    @Test
    @DisplayName("POST /coupon - should return 422 when expiration date is in the past")
    void shouldReturn422ForPastExpiration() throws Exception {
        var request = new CreateCouponRequest("ABC123", "desc", 1.0, PAST, false);

        mockMvc.perform(post("/coupon")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    @DisplayName("POST /coupon - should return 422 when discount value is below 0.5")
    void shouldReturn422ForLowDiscount() throws Exception {
        var request = new CreateCouponRequest("ABC123", "desc", 0.1, FUTURE, false);

        mockMvc.perform(post("/coupon")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    @DisplayName("POST /coupon - should return 422 when code results in fewer than 6 chars after sanitization")
    void shouldReturn422ForShortCodeAfterSanitization() throws Exception {
        var request = new CreateCouponRequest("@@@@@@", "desc", 1.0, FUTURE, false);

        mockMvc.perform(post("/coupon")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    @DisplayName("POST /coupon - should return 422 when code results in more than 6 chars after sanitization")
    void shouldReturn422ForLongCodeAfterSanitization() throws Exception {
        var request = new CreateCouponRequest("ABCDEFG", "desc", 1.0, FUTURE, false);

        mockMvc.perform(post("/coupon")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    @DisplayName("POST /coupon - should return 400 when required fields are missing")
    void shouldReturn400WhenRequiredFieldsMissing() throws Exception {
        mockMvc.perform(post("/coupon")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /coupon - should return 422 when discount is exactly at minimum boundary (0.5)")
    void shouldAcceptDiscountAtMinimumBoundary() throws Exception {
        var request = new CreateCouponRequest("ABC123", "desc", 0.5, FUTURE, false);

        mockMvc.perform(post("/coupon")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.discountValue").value(0.5));
    }

    // ---- GET /coupon/{id} ----

    @Test
    @DisplayName("GET /coupon/{id} - should return 200 with existing coupon")
    void shouldGetCoupon() throws Exception {
        var created = createCouponViaApi("ABC123", 1.0, FUTURE, false);
        var id = extractId(created);

        mockMvc.perform(get("/coupon/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.code").value("ABC123"));
    }

    @Test
    @DisplayName("GET /coupon/{id} - should return 404 when coupon does not exist")
    void shouldReturn404WhenNotFound() throws Exception {
        mockMvc.perform(get("/coupon/{id}", UUID.randomUUID()))
                .andExpect(status().isNotFound());
    }

    // ---- DELETE /coupon/{id} ----

    @Test
    @DisplayName("DELETE /coupon/{id} - should return 204 and perform soft delete")
    void shouldSoftDeleteCoupon() throws Exception {
        var created = createCouponViaApi("ABC123", 1.0, FUTURE, false);
        var id = extractId(created);

        mockMvc.perform(delete("/coupon/{id}", id))
                .andExpect(status().isNoContent());

        // Record must still exist — just with DELETED status
        mockMvc.perform(get("/coupon/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("DELETED"));
    }

    @Test
    @DisplayName("DELETE /coupon/{id} - should return 422 when coupon is already deleted")
    void shouldReturn422WhenAlreadyDeleted() throws Exception {
        var created = createCouponViaApi("ABC123", 1.0, FUTURE, false);
        var id = extractId(created);

        mockMvc.perform(delete("/coupon/{id}", id)).andExpect(status().isNoContent());
        mockMvc.perform(delete("/coupon/{id}", id)).andExpect(status().isUnprocessableEntity());
    }

    @Test
    @DisplayName("DELETE /coupon/{id} - should return 404 when coupon does not exist")
    void shouldReturn404OnDeleteNotFound() throws Exception {
        mockMvc.perform(delete("/coupon/{id}", UUID.randomUUID()))
                .andExpect(status().isNotFound());
    }

    // ---- Helpers ----

    private MvcResult createCouponViaApi(String code, double discount, Instant expiration, boolean published)
            throws Exception {
        var request = new CreateCouponRequest(code, "desc", discount, expiration, published);
        return mockMvc.perform(post("/coupon")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andReturn();
    }

    private String extractId(MvcResult result) throws Exception {
        var body = objectMapper.readTree(result.getResponse().getContentAsString());
        return body.get("id").asText();
    }
}
