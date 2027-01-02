package com.hotelreview.aiexplainer.contract;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

/** Request contract aligned with the Developer Portal's ExplanationRequest type. */
public record ExplanationRequest(
        @NotNull @Valid Operation operation,
        @NotNull @Valid Execution execution,
        JsonNode responseSchema) {
}
