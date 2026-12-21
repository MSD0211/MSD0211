package com.api.elifeconnect.dto.customer;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request payload for customer lookup by national ID")
public record CustomerLookupRequest(

        @NotBlank(message = "referenceId is required") @Size(max = 30) @Schema(description = "Unique reference ID for tracing the request", example = "REF123456789") String referenceId,

        @NotBlank(message = "nationalId is required") @Size(max = 30) @Schema(description = "Customer national identification number", example = "12345678") String nationalId) {
    }
    

    