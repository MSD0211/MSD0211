package com.api.elifeconnect.dto.agent;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Agent unbilled commission response")
public record AgentUnbilledCommissionResponse(
        String agentCode,
        String singleCommission,
        String firstPremiumCommission,
        String firstYearRenewalCommission,
        String renewalCommission,
        String recoveries,
        String netUnbilledCommission,
        Integer transactionCount
        ) {}
