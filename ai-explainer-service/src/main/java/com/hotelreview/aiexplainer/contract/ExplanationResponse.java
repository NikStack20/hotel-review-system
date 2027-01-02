package com.hotelreview.aiexplainer.contract;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

/** Structured output contract aligned with the Developer Portal validator. */
public record ExplanationResponse(
        @NotBlank @Size(max = 500) String summary,
        @NotNull @Size(max = 8) List<@NotBlank @Size(max = 500) String> observedFacts,
        @NotNull @Size(max = 8) List<@NotBlank @Size(max = 500) String> interpretation,
        @NotNull @Size(max = 8) List<@NotBlank @Size(max = 500) String> limitations) {
}
