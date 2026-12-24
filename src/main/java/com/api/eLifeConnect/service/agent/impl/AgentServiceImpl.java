package com.api.elifeconnect.service.agent.impl;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.api.elifeconnect.Utility.WebClientUtil;
import com.api.elifeconnect.dto.agent.AgentAuthenticationRequest;
import com.api.elifeconnect.dto.agent.AgentAuthenticationResponse;
import com.api.elifeconnect.dto.agent.AgentClaimDuesRequest;
import com.api.elifeconnect.dto.agent.AgentClaimDuesResponse;
import com.api.elifeconnect.dto.agent.AgentCommissionTransactionsRequest;
import com.api.elifeconnect.dto.agent.AgentCommissionTransactionsResponse;
import com.api.elifeconnect.dto.agent.AgentCustomersRequest;
import com.api.elifeconnect.dto.agent.AgentCustomersResponse;
import com.api.elifeconnect.dto.agent.CommissionStatementRequest;
import com.api.elifeconnect.service.agent.AgentService;
import com.api.elifeconnect.dto.agent.AgentProfileRequest;
import com.api.elifeconnect.dto.agent.AgentProfileResponse;
import com.api.elifeconnect.dto.agent.AgentUnbilledCommissionRequest;
import com.api.elifeconnect.dto.agent.AgentUnbilledCommissionResponse;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class AgentServiceImpl implements AgentService {

    private final WebClientUtil client;

    @Value("${elife.api.baseurl}")
    private String eLifeApiBaseUrl;

    @Value("${elife.api.agent.authentication.url}")
    private String eLifeApiAgentAuthenticationUrl;

    @Value("${elife.api.agent.commission.statement.url}")
    private String eLifeApiAgentCommissionStatementUrl;

    @Value("${elife.api.agent.profile.url}")
    private String eLifeApiAgentProfileUrl;

    @Value("${elife.api.agent.commission.transactions.url}")
    private String eLifeApiAgentCommissionTransactionsUrl;

    @Value("${elife.api.agent.commission.unbilled.url}")
    private String eLifeApiAgentUnbilledCommissionUrl;

    @Value("${elife.api.agent.customers.policy.list.url}")
    private String eLifeApiAgentCustomersResponseUrl;

    @Value("${elife.api.agent.claim.dues.url}")
    private String eLifeApiAgentClaimsDuesResponseUrl;

    public AgentServiceImpl(WebClientUtil client) {
        this.client = client;
    }

    @Override
    public AgentAuthenticationResponse agentAuthentication(AgentAuthenticationRequest req) {
        String url = eLifeApiBaseUrl + eLifeApiAgentAuthenticationUrl;
        System.out.println("URL::" + url);

        // Call WebClientUtil (reactive) and block for MVC
        return client.post(url, req, Map.of(), AgentAuthenticationResponse.class)
                .block(); // convert Mono → object
    }

    @Override
    public byte[] generateCommissionStatement(CommissionStatementRequest commissionStatementRequest) {
        String url = eLifeApiBaseUrl + eLifeApiAgentCommissionStatementUrl;
        log.error("URL::" + url);

        return client.downloadPdf(url, commissionStatementRequest, Map.of()).block();
    }

    @Override
    public AgentProfileResponse agentProfile(AgentProfileRequest req) {
        String url = eLifeApiBaseUrl + eLifeApiAgentProfileUrl;
        System.out.println("REQUEST AGENCY CODE::" + req.agencyCode());
        System.out.println("URL::" + url);
        return client.post(url, req, Map.of(), AgentProfileResponse.class).block();
    }

    @Override
    public AgentCommissionTransactionsResponse agentCommissionTransactions(AgentCommissionTransactionsRequest req) {
        String url = eLifeApiBaseUrl + eLifeApiAgentCommissionTransactionsUrl;
        System.out.println("REQUEST AGENCY CODE::" + req.agencyCode());
        System.out.println("URL::" + url);
        return client.post(url, req, Map.of(), AgentCommissionTransactionsResponse.class).block();
    }

    @Override
    public AgentUnbilledCommissionResponse agentUnbilledCommission(AgentUnbilledCommissionRequest req) {
        String url = eLifeApiBaseUrl + eLifeApiAgentUnbilledCommissionUrl;
        System.out.println("REQUEST AGENCY CODE::" + req.agencyCode());
        System.out.println("URL::" + url);
        return client.post(url, req, Map.of(), AgentUnbilledCommissionResponse.class).block();
    }

    @Override
    public AgentCustomersResponse agentCustomers(AgentCustomersRequest req) {
        String url = eLifeApiBaseUrl + eLifeApiAgentCustomersResponseUrl;
        System.out.println("REQUEST AGENCY CODE::" + req.agencyCode());
        System.out.println("URL::" + url);
        return client.post(url, req, Map.of(), AgentCustomersResponse.class).block();
    }

    @Override
    public AgentClaimDuesResponse agentClaimsDues(AgentClaimDuesRequest req) {
        String url = eLifeApiBaseUrl + eLifeApiAgentClaimsDuesResponseUrl;
        System.out.println("REQUEST AGENCY CODE::" + req.agencyCode());
        System.out.println("URL::" + url);
        return client.post(url, req, Map.of(), AgentClaimDuesResponse.class).block();
    }
}
