package com.api.elifeconnect.controller.mauritius.plan;

import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.elifeconnect.aop.ApiShortNames;
import com.api.elifeconnect.aop.LogApiCall;
import com.api.elifeconnect.common.response.ApiResponse;
import com.api.elifeconnect.common.response.ApiResponseBuilder;
import com.api.elifeconnect.dto.plan.Details.PlanDetailsRequest;
import com.api.elifeconnect.dto.plan.Details.PlanDetailsResponse;
import com.api.elifeconnect.service.plan.PlanDetailsService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController("mauritiusPlanController")
@RequestMapping("/api/v1/mauritius/plan")
@Tag(name = "Plan Services", description = "Endpoints for Mauritius insurance plan details")
public class PlanController {

    private final PlanDetailsService planDetailsService;
    private final ApiResponseBuilder responseBuilder;

    @Autowired
    public PlanController(PlanDetailsService planDetailsService) {
        this.planDetailsService = planDetailsService;
        this.responseBuilder = new ApiResponseBuilder();
    }

    @PostMapping("/details")
    @PreAuthorize("hasAuthority('mauritius.api.read')")
    @LogApiCall(value = "Plan Details API", shortName = ApiShortNames.PLAN_DETAILS)
    @Operation(summary = "Get Plan Details", description = "Retrieves insurance plan details and benefits for Mauritius.")
    @io.swagger.v3.oas.annotations.responses.ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Plan details retrieved successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid request payload"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Unauthorized request"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Forbidden - insufficient permissions"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<ApiResponse<PlanDetailsResponse>> getPlanDetails(
            @Valid @RequestBody PlanDetailsRequest planDetailsRequest,
            HttpServletRequest request) {

        MDC.put("apiName", "Plan Details API");
        PlanDetailsResponse response = planDetailsService.getPlanDetails(planDetailsRequest);
        ApiResponse<PlanDetailsResponse> body = responseBuilder.success(request, "Plan Details Successful", response);

        return ResponseEntity.ok(body);
    }
}
