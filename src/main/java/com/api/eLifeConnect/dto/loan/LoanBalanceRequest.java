package com.api.elifeconnect.dto.loan;

import com.fasterxml.jackson.annotation.JsonAlias;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoanBalanceRequest(
        @NotBlank(message = "referenceId is required")
        @Size(max = 30, message = "referenceId should be less than 30 characters")
        @Schema(description = "Unique reference ID for tracing the request", example = "REF123456789")
        @JsonAlias({"referenceNo"})
        String referenceId,
        @NotBlank(message = "policyNumber is required")
        @Size(max = 12, message = "policyNumber should be less than 9 characters")
        @Schema(description = "Policy Number", example = "2585685")
        String policyNumber) {

}
