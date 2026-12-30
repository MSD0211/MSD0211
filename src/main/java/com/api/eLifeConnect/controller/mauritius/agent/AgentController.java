package com.api.elifeconnect.controller.mauritius.agent;

import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.api.elifeconnect.aop.ApiShortNames;
import com.api.elifeconnect.aop.LogApiCall;
import com.api.elifeconnect.common.response.ApiResponse;
import com.api.elifeconnect.common.response.ApiResponseBuilder;
import com.api.elifeconnect.dto.agent.AgentClaimDuesRequest;
import com.api.elifeconnect.dto.agent.AgentClaimDuesResponse;
import com.api.elifeconnect.dto.agent.AgentCommissionTransactionsRequest;
import com.api.elifeconnect.dto.agent.AgentCommissionTransactionsResponse;
import com.api.elifeconnect.dto.agent.AgentCustomersRequest;
import com.api.elifeconnect.dto.agent.AgentCustomersResponse;
import com.api.elifeconnect.dto.agent.AgentProfileRequest;
import com.api.elifeconnect.dto.agent.AgentProfileResponse;
import com.api.elifeconnect.service.agent.AgentService;
import com.api.elifeconnect.dto.agent.AgentUnbilledCommissionRequest;
import com.api.elifeconnect.dto.agent.AgentUnbilledCommissionResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController("mauritiusAgentController")
@RequestMapping("/api/v1/mauritius/agent")
@Tag(name = "Agent Services", description = "Endpoints for Mauritius agent APIs")
public class AgentController {

    private final AgentService agentService;
    private final ApiResponseBuilder responseBuilder;

    @Autowired
    public AgentController(AgentService agentService) {
        this.agentService = agentService;
        this.responseBuilder = new ApiResponseBuilder();
    }

    @PostMapping("/profile")
    @PreAuthorize("hasAuthority('mauritius.api.read')")
    @LogApiCall(value = "Agent Profile API", shortName = ApiShortNames.AGENT_PROFILE)
    @Operation(summary = "Agent Profile", description = "Retrieves agent profile details.")
    public ResponseEntity<ApiResponse<AgentProfileResponse>> getAgentProfile(
            @Valid @RequestBody AgentProfileRequest agentProfileRequest,
            HttpServletRequest request) {

        MDC.put("apiName", "Agent Profile API");
        AgentProfileResponse response = agentService.agentProfile(agentProfileRequest);
        ApiResponse<AgentProfileResponse> body = responseBuilder.success(request, "Agent Profile Successful", response);
        return ResponseEntity.ok(body);
    }

    @PostMapping("/commission/transactions")
    @PreAuthorize("hasAuthority('mauritius.api.read')")
    @LogApiCall(value = "Agent Commission Transactions API", shortName = ApiShortNames.AGENT_COMMISSION_TRANSACTIONS)
    @Operation(summary = "Agent Commission Transactions", description = "Retrieves agent commission transactions.")
    public ResponseEntity<ApiResponse<AgentCommissionTransactionsResponse>> getAgentCommissionTransactions(
            @Valid @RequestBody AgentCommissionTransactionsRequest agentCommTransRequest,
            HttpServletRequest request) {

        MDC.put("apiName", "Agent Commission Transactions API");
        AgentCommissionTransactionsResponse response = agentService.agentCommissionTransactions(agentCommTransRequest);
        ApiResponse<AgentCommissionTransactionsResponse> body = responseBuilder.success(request,
                "Agent Commission Transactions Successful", response);
        return ResponseEntity.ok(body);
    }

    @PostMapping("/commission/unbilled")
    @PreAuthorize("hasAuthority('mauritius.api.read')")
    @LogApiCall(value = "Agent Unbilled Commission API", shortName = ApiShortNames.AGENT_UNBILLED)
    @Operation(summary = "Agent Unbilled Commission", description = "Retrieves agent unbilled commission summary.")
    public ResponseEntity<ApiResponse<AgentUnbilledCommissionResponse>> getAgentUnbilledCommission(
            @Valid @RequestBody AgentUnbilledCommissionRequest unbilledRequest,
            HttpServletRequest request) {

        MDC.put("apiName", "Agent Unbilled Commission API");
        AgentUnbilledCommissionResponse response = agentService.agentUnbilledCommission(unbilledRequest);
        ApiResponse<AgentUnbilledCommissionResponse> body = responseBuilder.success(request,
                "Agent Unbilled Commission Successful", response);
        return ResponseEntity.ok(body);
    }

    @PostMapping("/customers")
    @PreAuthorize("hasAuthority('mauritius.api.read')")
    @LogApiCall(value = "Agent Customers API", shortName = ApiShortNames.AGENT_CUSTOMERS)
    @Operation(summary = "Agent Customers", description = "Retrieves details of all the customers of the agent.")
    public ResponseEntity<ApiResponse<AgentCustomersResponse>> getAgentCustomers(
            @Valid @RequestBody AgentCustomersRequest agentCustomersRequest,
            HttpServletRequest request) {

        MDC.put("apiName", "Agent Customers API");
        AgentCustomersResponse response = agentService.agentCustomers(agentCustomersRequest);
        ApiResponse<AgentCustomersResponse> body = responseBuilder.success(request,
                "Agent Customers Successful", response);
        return ResponseEntity.ok(body);
    }

    @PostMapping("/claim/dues")
    @PreAuthorize("hasAuthority('mauritius.api.read')")
    @LogApiCall(value = "Agent Claim Dues API", shortName = ApiShortNames.AGENT_CLAIM_DUES)
    @Operation(summary = "Agent Claim Dues", description = "Retrieves claim dues of all the customers of the agent.")
    public ResponseEntity<ApiResponse<AgentClaimDuesResponse>> getAgentClaimDues(
            @Valid @RequestBody AgentClaimDuesRequest agentClaimDuesRequest,
            HttpServletRequest request) {

        MDC.put("apiName", "Agent Claim Dues API");
        AgentClaimDuesResponse response = agentService.agentClaimsDues(agentClaimDuesRequest);
        ApiResponse<AgentClaimDuesResponse> body = responseBuilder.success(request,
                "Agent Claim Dues Successful", response);
        return ResponseEntity.ok(body);
    }
}
