package com.api.elifeconnect.dto.agent;

import java.util.List;

public record ClaimDetail(String policyNumber, String customerId, String claimTypeCode, String claimDueDate,
                String intimationDate, String statusCode, String grossAmount, String bonusAmount,
                String totalDeductions,
                String netAmount, String settlementDate, String claimantName, String planCode, String policyStatusCode,
                Address claimantAddress, String sumAssured, Integer policyTerm, List<ClaimMilestone> milestones,
                List<ClaimDeduction> deductions) {
}
