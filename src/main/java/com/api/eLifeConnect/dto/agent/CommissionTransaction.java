package com.api.elifeconnect.dto.agent;

public record CommissionTransaction(String transactionId, String policyNumber, String customerName, String agentCode,
                String premiumDueDate, String adjustmentDate, String paymentRecoveryFlag, String entryTypeCode,
                Boolean billed,
                String billedDate, String batchNumber, String premium, String commission, String signedCommission,
                String commissionTypeCode, Integer commissionPercentage, Integer commissionYear, String planCode,
                String policyModeCode) {
}
