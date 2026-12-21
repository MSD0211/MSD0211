package com.api.elifeconnect.dto.agent;

public record AgentProfileResponse(String agentCode, String agentName, String agentMobile, String agentEmail,
                String agentTypeCode, String appointmentDate, String licenceNumber, String licenceExpiryDate,
                String licenceStatusCode, String exitDate, String branchCode) {
}
