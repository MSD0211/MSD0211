package com.api.elifeconnect.dto.customer;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Deduction line item applied to a claim settlement")
public record ClaimDeduction(
        @Schema(description = "Deduction type code", example = "LOAN_RECOV")
        String code,

        @Schema(description = "Description of the deduction", example = "Outstanding policy loan recovery")
        String description,

        @Schema(description = "Deduction amount", example = "15000.00")
        String amount) {
}
