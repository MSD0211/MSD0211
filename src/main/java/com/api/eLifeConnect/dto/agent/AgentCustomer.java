package com.api.elifeconnect.dto.agent;

import java.util.List;

public record AgentCustomer(String customerId, String fullName, String mobileNumber, String email,
                Address address, String kycStatus, String kycDueDate, String agentCode, List<AgentPolicy> policies) {
}
