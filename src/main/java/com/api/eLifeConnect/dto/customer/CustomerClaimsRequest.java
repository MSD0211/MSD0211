package com.api.elifeconnect.dto.customer;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request payload for retrieving customer claims")
public record CustomerClaimsRequest(
        @NotBlank(message = "referenceId is required")
        @Size(max = 30)
        @Schema(description = "Unique reference ID for tracing the request", example = "REF123456789")
        String referenceId,

        @NotBlank(message = "customerId is required")
        @Size(max = 6)
        @Schema(description = "Unique customer identifier", example = "C12345")
        String customerId) {
}
