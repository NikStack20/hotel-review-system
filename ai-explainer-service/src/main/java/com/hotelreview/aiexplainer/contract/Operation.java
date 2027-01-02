package com.hotelreview.aiexplainer.contract;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record Operation(
        @NotBlank @Size(max = 64) String serviceId,
        @NotBlank @Size(max = 160) String operationId,
        @NotBlank
        @Pattern(regexp = "GET|POST|PUT|PATCH|DELETE|OPTIONS|HEAD")
        String method,
        @NotBlank
        @Size(max = 512)
        @Pattern(regexp = "^/[^?#]*$")
        String pathTemplate,
        @Size(max = 500) String summary,
        @Size(max = 1500) String description) {
}
