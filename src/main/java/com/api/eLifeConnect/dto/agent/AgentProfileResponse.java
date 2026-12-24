package com.api.elifeconnect.dto.agent;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Agent profile response")
public record AgentProfileResponse(
        String agentCode, String agentName, String agentMobile, String agentEmail,
        String agentTypeCode, String appointmentDate, String licenceNumber,
        String licenceExpiryDate, String licenceStatusCode, String exitDate, String branchCode
        ) {}
