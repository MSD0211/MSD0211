package com.api.elifeconnect.dto.agent;

public record AgentUnbilledCommissionResponse(String agentCode, String singleCommission,
                String firstPremiumCommission, String firstYearRenewalCommission, String renewalCommission,
                String recoveries,
                String netUnbilledCommission, Integer transactionCount) {
}
