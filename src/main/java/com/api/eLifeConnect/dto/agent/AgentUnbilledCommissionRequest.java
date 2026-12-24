package com.api.elifeconnect.dto.agent;

import com.fasterxml.jackson.annotation.JsonAlias;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request payload for agent unbilled commission")
public record AgentUnbilledCommissionRequest(
        @NotBlank(message = "referenceNo is required")
        @Size(max = 30)
        @JsonAlias({"referenceId"})
        @Schema(example = "REF001")
        String referenceNo,
        @NotBlank(message = "agencyCode is required")
        @Size(max = 12)
        @Schema(example = "04500477")
        String agencyCode
        ) {}
