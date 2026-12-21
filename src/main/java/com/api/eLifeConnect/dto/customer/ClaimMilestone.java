package com.api.elifeconnect.dto.customer;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Processing milestone in a claim lifecycle")
public record ClaimMilestone(
        @Schema(description = "Claim processing stage name", example = "DOCUMENT_VERIFICATION")
        String stage,

        @Schema(description = "Milestone status", example = "COMPLETED")
        String status,

        @Schema(description = "Timestamp or date when the milestone occurred", example = "2026-09-10T10:30:00Z")
        String occurredAt,

        @Schema(description = "Additional remarks for the milestone", example = "All required documents verified")
        String remarks) {
}
