package com.api.elifeconnect.dto.customer;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Request payload for customer authentication")
public record CustomerAuthenticationRequest(

        @NotBlank(message = "referenceId is required")
        @Size(max = 30)
        @Schema(description = "Unique reference ID for tracing the request", example = "REF123456789")
        String referenceId,
        
        @NotBlank(message = "clientId is required")
        @Size(max = 9)
        @Schema(description = "Unique customer/client identifier", example = "CL0012345")
        String clientId
) {}