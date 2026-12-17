package com.api.elifeconnect.dto.customer;

import jakarta.validation.constraints.*;

public record CustomerNationalIdAuthenticationRequest(
        @NotBlank(message = "referenceId is required")
        @Size(max = 30)
        String referenceId,
        @NotBlank(message = "nationalId is required")
        @Size(max = 20)
        String nationalId
        ) {}
