package com.hotelreview.aiexplainer.contract;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record Execution(
        @Min(100) @Max(599) int status,
        @PositiveOrZero long durationMs,
        @NotBlank
        @Size(max = 128)
        @Pattern(regexp = "(?i)^application/(?:[a-z0-9.+-]+\\+)?json(?:\\s*;.*)?$")
        String responseContentType,
        @NotNull JsonNode responseBody) {
}
