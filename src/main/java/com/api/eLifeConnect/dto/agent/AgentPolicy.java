package com.api.elifeconnect.dto.agent;

public record AgentPolicy(String policyNumber, String customerId, String customerName, String planCode,
                String productName, String statusCode, String statusChangedOn, String commencementDate,
                String maturityDate,
                Integer policyTerm, String policyTermUnit, Integer premiumPayingTerm, String sumAssured,
                String premiumMode,
                String installmentPremium, String lateFee, Integer gapCount, String gapPremium,
                String nextPremiumDueDate,
                String lastPremiumPaidDate, String agentCode, String branchCode) {
}
