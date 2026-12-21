package com.api.elifeconnect.dto.agent;

public record AgentCommissionTransactionsRequest(String referenceNo, String agencyCode, String fromDate,
                String toDate, String batchNumber) {
}
