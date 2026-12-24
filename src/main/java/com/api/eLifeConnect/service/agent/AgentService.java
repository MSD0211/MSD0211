package com.api.elifeconnect.service.agent;

import com.api.elifeconnect.dto.agent.AgentAuthenticationRequest;
import com.api.elifeconnect.dto.agent.AgentAuthenticationResponse;
import com.api.elifeconnect.dto.agent.AgentClaimDuesRequest;
import com.api.elifeconnect.dto.agent.AgentClaimDuesResponse;
import com.api.elifeconnect.dto.agent.AgentCommissionTransactionsRequest;
import com.api.elifeconnect.dto.agent.AgentCommissionTransactionsResponse;
import com.api.elifeconnect.dto.agent.AgentCustomersRequest;
import com.api.elifeconnect.dto.agent.AgentCustomersResponse;
import com.api.elifeconnect.dto.agent.CommissionStatementRequest;
import com.api.elifeconnect.dto.agent.AgentProfileRequest;
import com.api.elifeconnect.dto.agent.AgentProfileResponse;
import com.api.elifeconnect.dto.agent.AgentUnbilledCommissionRequest;
import com.api.elifeconnect.dto.agent.AgentUnbilledCommissionResponse;

public interface AgentService {

    AgentAuthenticationResponse agentAuthentication(AgentAuthenticationRequest req);

    byte[] generateCommissionStatement(CommissionStatementRequest commissionStatementRequest);

    AgentProfileResponse agentProfile(AgentProfileRequest req);

    AgentCommissionTransactionsResponse agentCommissionTransactions(AgentCommissionTransactionsRequest req);

    AgentUnbilledCommissionResponse agentUnbilledCommission(AgentUnbilledCommissionRequest req);

    AgentCustomersResponse agentCustomers(AgentCustomersRequest req);

    AgentClaimDuesResponse agentClaimsDues(AgentClaimDuesRequest req);
}
