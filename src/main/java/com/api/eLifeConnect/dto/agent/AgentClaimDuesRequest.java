package com.api.elifeconnect.dto.agent;

import com.fasterxml.jackson.annotation.JsonAlias;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request payload for agent claims dues")
public record AgentClaimDuesRequest(

        @NotBlank(message = "referenceId is required") @Size(max = 30, message = "referenceId should be less than 30 characters") @Schema(description = "Unique reference ID for tracing the request", example = "REF123456789") @JsonAlias({"referenceNo"}) String referenceId,

        @NotBlank(message = "agencyCode is required") @Size(max = 12, message = "agencyCode should be less than 12 characters") @Schema(description = "Agency Code of the Agent", example = "04500137") String agencyCode) {
}
