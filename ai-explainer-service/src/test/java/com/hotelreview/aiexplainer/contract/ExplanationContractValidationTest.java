package com.hotelreview.aiexplainer.contract;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class ExplanationContractValidationTest {

    private static ValidatorFactory validatorFactory;
    private static Validator validator;
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    @BeforeAll
    static void setUp() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        validatorFactory.close();
    }

    @Test
    void acceptsAValidPortalCompatibleRequest() throws Exception {
        JsonNode responseBody = OBJECT_MAPPER.readTree("{\"id\":\"h-101\",\"name\":\"Example Hotel\"}");
        ExplanationRequest request = new ExplanationRequest(
                new Operation("hotel", "getHotelById", "GET", "/hotels/{hotelId}", "Get hotel", null),
                new Execution(200, 572, "application/json", responseBody),
                null);

        assertThat(validator.validate(request)).isEmpty();
    }

    @Test
    void rejectsUnsupportedHttpMethods() throws Exception {
        JsonNode responseBody = OBJECT_MAPPER.readTree("{\"id\":\"h-101\"}");
        ExplanationRequest request = new ExplanationRequest(
                new Operation("hotel", "getHotelById", "TRACE", "/hotels/{hotelId}", null, null),
                new Execution(200, 20, "application/json", responseBody),
                null);

        assertThat(validator.validate(request))
                .extracting("message")
                .contains("must match \"GET|POST|PUT|PATCH|DELETE|OPTIONS|HEAD\"");
    }

    @Test
    void rejectsNonJsonContentTypes() throws Exception {
        JsonNode responseBody = OBJECT_MAPPER.readTree("{\"message\":\"ok\"}");
        ExplanationRequest request = new ExplanationRequest(
                new Operation("user", "listUsers", "GET", "/users", null, null),
                new Execution(200, 10, "text/html", responseBody),
                null);

        assertThat(validator.validate(request)).hasSize(1);
    }

    @Test
    void rejectsInvalidStatusAndUnsafePathTemplate() throws Exception {
        JsonNode responseBody = OBJECT_MAPPER.readTree("{}");
        ExplanationRequest request = new ExplanationRequest(
                new Operation("rating", "getRatings", "GET", "/ratings?debug=true", null, null),
                new Execution(99, 0, "application/json", responseBody),
                null);

        assertThat(validator.validate(request)).hasSize(2);
    }

    @Test
    void validatesStructuredResponseSections() {
        ExplanationResponse response = new ExplanationResponse(
                "Request completed.",
                java.util.List.of("HTTP status was 200."),
                java.util.List.of("The response appears to represent a hotel."),
                java.util.List.of("Based only on the supplied response."));

        assertThat(validator.validate(response)).isEmpty();
    }

    @Test
    void rejectsResponseSectionsWithTooManyItems() {
        ExplanationResponse response = new ExplanationResponse(
                "Request completed.",
                java.util.Collections.nCopies(9, "fact"),
                java.util.List.of("Interpretation"),
                java.util.List.of("Limitation"));

        assertThat(validator.validate(response)).hasSize(1);
    }
}
