package com.api.elifeconnect.dto.customer;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

@Schema(description = "Policy summary and coverage details for a customer")
public record Policy(
        @Schema(description = "Unique policy number", example = "POL123456789") String policyNumber,

        @Schema(description = "Unique customer identifier", example = "C12345") String customerId,

        @Schema(description = "Full name of the customer", example = "Jane Doe") String customerName,

        @Schema(description = "Insurance plan code", example = "PLN001") String planCode,

        @Schema(description = "Name of the insurance product", example = "Endowment Assurance Plan") String productName,

        @Schema(description = "Current policy status code", example = "INFORCE") String statusCode,

        @Schema(description = "Current policy status description", example = "Fully Paidup") String statusCodeDesc,

        @Schema(description = "Date when the policy status last changed", example = "2026-01-10") String statusChangedOn,

        @Schema(description = "Policy commencement date", example = "2020-01-15") String commencementDate,

        @Schema(description = "Policy maturity date", example = "2040-01-15") String maturityDate,

        @Schema(description = "Total policy term in years", example = "20") Integer policyTerm,

        @Schema(description = "Premium paying term in years", example = "15") Integer premiumPayingTerm,

        @Schema(description = "Sum assured amount", example = "1000000.00") String sumAssured,

        @Schema(description = "Premium payment mode code", example = "MONTHLY") String premiumModeCode,

        @Schema(description = "Premium payment mode description", example = "YEARLY") String premiumModeCodeDesc,

        @Schema(description = "Installment premium amount", example = "5500.00") String installmentPremium,

        @Schema(description = "Next premium due date", example = "2026-11-15") String nextPremiumDueDate,

        @Schema(description = "Date of the last paid premium", example = "2026-10-15") String lastPremiumPaidDate,

        @Schema(description = "Servicing agent code", example = "AGT007") String agentCode,

        @Schema(description = "Servicing branch code", example = "BR001") String branchCode,

        @Schema(description = "Total accrued bonus amount", example = "125000.00") String totalAccruedBonus,

        @Schema(description = "Maximum eligible policy loan amount", example = "250000.00") String eligibleLoanAmount,

        @Schema(description = "Current policy surrender value", example = "300000.00") String surrenderValue,

        @Schema(description = "Number of pending claims on the policy", example = "0") Integer pendingClaimCount,

        @Schema(description = "Customer ID of the life assured", example = "C12345") String lifeAssuredCustomerId,

        @Schema(description = "Customer ID of the proposer", example = "C12345") String proposerCustomerId,

        @Schema(description = "Indicates whether the proposer and life assured are the same person", example = "true") Boolean proposerAndLifeAssuredSame,

        @Schema(description = "List of nominees registered under the policy") List<Nominee> nominees,

        @Schema(description = "List of riders attached to the policy") List<Rider> riders) {
}
