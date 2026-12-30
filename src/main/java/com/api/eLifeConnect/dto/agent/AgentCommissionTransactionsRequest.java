package com.api.elifeconnect.dto.agent;

import com.fasterxml.jackson.annotation.JsonAlias;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request payload for agent commission transactions")
public record AgentCommissionTransactionsRequest(
        @NotBlank(message = "referenceId is required") @Size(max = 30, message = "referenceId should be less than 30 characters") @Schema(description = "Unique reference ID for tracing the request", example = "REF123456789") @JsonAlias({"referenceNo"}) String referenceId,
        @NotBlank(message = "agencyCode is required") @Size(max = 12, message = "agencyCode should be less than 12 characters") @Schema(description = "Agency Code of the Agent", example = "04500137") String agencyCode,
        @NotBlank(message = "fromDate is required") @Size(max = 10, message = "fromDate should be less than 10 characters") @Schema(description = "Date from which the transactions are required", example = "2026-07-03") String fromDate,
        @NotBlank(message = "toDate is required") @Size(max = 10, message = "toDate should be less than 10 characters") @Schema(description = "Date to which the transactions are required", example = "2026-07-28") String toDate,
        @NotBlank(message = "batchNumber is required") @Size(max = 12, message = "batchNumber should be less than 12 characters") @Schema(description = "Unique reference ID for tracing the request", example = "2026000002") String batchNumber) {
}
