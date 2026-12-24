package com.api.elifeconnect.dto.agent;

import com.fasterxml.jackson.annotation.JsonAlias;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request payload for agent profile")
public record AgentProfileRequest(
                @NotBlank(message = "referenceNo is required") @Size(max = 30, message = "referenceId should be less than 30 characters") @JsonAlias({
                                "referenceId" }) @Schema(description = "Reference ID for tracing", example = "REF001") String referenceNo,
                @NotBlank(message = "agencyCode is required") @Size(max = 12, message = "agencyCode should be less than 12 characters") @Schema(description = "Agent code", example = "04500477") String agencyCode) {
}
