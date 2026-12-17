package com.api.elifeconnect.controller.lanka.revival;

import com.api.elifeconnect.common.response.ApiResponseBuilder;
import com.api.elifeconnect.service.revival.RevivalService;

import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.elifeconnect.aop.ApiShortNames;
import com.api.elifeconnect.aop.LogApiCall;
import com.api.elifeconnect.common.response.ApiResponse;
import com.api.elifeconnect.dto.agent.RevivalQuotationResponse;
import com.api.elifeconnect.dto.policy.PolicyRevivalQuotationRequest;

import jakarta.servlet.http.HttpServletRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/lanka/agent")
@Tag(name = "Revival Services", description = "Endpoints for Lanka revival functions")
public class LankaRevivalController {

    private final RevivalService revivalService;
    private final ApiResponseBuilder responseBuilder;

    @Autowired
    public LankaRevivalController(RevivalService revivalService) {
        this.revivalService = revivalService;
        this.responseBuilder = new ApiResponseBuilder();
    }

    @PostMapping("/revivalquotation")
    @PreAuthorize("hasAuthority('lanka.api.read')")
    @LogApiCall(value = "AgentRevivalQuotationAPI", shortName = ApiShortNames.POLICY_REVIVAL_QUOT)
    @Operation(summary = "Revival Quotation", description = "Calculates the revival quotation for a lapsed Lanka policy.")
    @io.swagger.v3.oas.annotations.responses.ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Revival quotation retrieved successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid request payload"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Unauthorized request"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Forbidden - insufficient permissions"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<ApiResponse<RevivalQuotationResponse>> revivalQuotation(
            @Valid @RequestBody PolicyRevivalQuotationRequest revivalQuotationRequest,
            HttpServletRequest request) {

        MDC.put("apiName", "AgentRevivalQuotationAPI");
        RevivalQuotationResponse response = revivalService.fetchRevivalQuotation(revivalQuotationRequest);
        System.out.println("RESPONSE ::" + response.message());
        ApiResponse<RevivalQuotationResponse> body = responseBuilder.success(request,
                "Revival quotation success", response);

        return ResponseEntity.ok(body);
    }

}
