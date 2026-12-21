package com.api.elifeconnect.dto.customer;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

@Schema(description = "Detailed information for a customer insurance claim")
public record ClaimDetail(
                @Schema(description = "Policy number associated with the claim", example = "POL123456789")
                String policyNumber,

                @Schema(description = "Unique customer identifier", example = "C12345")
                String customerId,

                @Schema(description = "Claim type code", example = "MATURITY")
                String claimTypeCode,

                @Schema(description = "Date when the claim became due", example = "2026-09-01")
                String claimDueDate,

                @Schema(description = "Date when the claim was intimated", example = "2026-09-05")
                String intimationDate,

                @Schema(description = "Current claim status code", example = "SETTLED")
                String statusCode,

                @Schema(description = "Gross claim amount before deductions", example = "1125000.00")
                String grossAmount,

                @Schema(description = "Bonus amount included in the claim", example = "125000.00")
                String bonusAmount,

                @Schema(description = "Total deductions applied to the claim", example = "15000.00")
                String totalDeductions,

                @Schema(description = "Net payable claim amount after deductions", example = "1110000.00")
                String netAmount,

                @Schema(description = "Date when the claim was settled", example = "2026-09-20")
                String settlementDate,

                @Schema(description = "Full name of the claimant", example = "Jane Doe")
                String claimantName,

                @Schema(description = "Insurance plan code of the claimed policy", example = "PLN001")
                String planCode,

                @Schema(description = "Status code of the policy at claim time", example = "MATURED")
                String policyStatusCode,

                @Schema(description = "Postal address of the claimant")
                Address claimantAddress,

                @Schema(description = "Policy sum assured amount", example = "1000000.00")
                String sumAssured,

                @Schema(description = "Policy term in years", example = "20")
                Integer policyTerm,

                @Schema(description = "List of processing milestones for the claim")
                List<ClaimMilestone> milestones,

                @Schema(description = "List of deductions applied to the claim")
                List<ClaimDeduction> deductions) {
}
