package com.api.elifeconnect.controller.mauritius.loan;

import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.elifeconnect.aop.ApiShortNames;
import com.api.elifeconnect.aop.LogApiCall;
import com.api.elifeconnect.common.response.ApiResponse;
import com.api.elifeconnect.common.response.ApiResponseBuilder;
import com.api.elifeconnect.dto.loan.LoanBalanceRequest;
import com.api.elifeconnect.dto.loan.LoanBalanceResponse;
import com.api.elifeconnect.dto.loan.LoanEligibilityRequest;
import com.api.elifeconnect.dto.loan.LoanEligibilityResponse;
import com.api.elifeconnect.service.loan.LoanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController("MauritiusLoanController")
@RequestMapping("/api/v1/mauritius/loan")
@Tag(name = "Loan Services", description = "Endpoints for Mauritius loan eligibility and balance")
public class LoanController {

        private final LoanService loanService;
        private final ApiResponseBuilder responseBuilder;

        @Autowired
        public LoanController(LoanService loanService) {
                this.loanService = loanService;
                this.responseBuilder = new ApiResponseBuilder();
        }

        @PostMapping("/eligibility")
        @PreAuthorize("hasAuthority('mauritius.api.read')")
        @LogApiCall(value = "LoanEligibilityAPI", shortName = ApiShortNames.CUSTOMER_LOAN_ELIGIBILITY)
        @Operation(summary = "Loan Eligibility", description = "Fetches the loan Eligibility for a given Policy Number.")
        @io.swagger.v3.oas.annotations.responses.ApiResponses(value = {
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Loan Eligibility Details successful"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid request payload"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Unauthorized request"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Forbidden - insufficient permissions"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error")
        })
        public ResponseEntity<ApiResponse<LoanEligibilityResponse>> loanEligibility(
                        @Valid @RequestBody LoanEligibilityRequest loanEligibilityRequest,
                        HttpServletRequest request) {

                MDC.put("apiName", "LoanEligibilityAPI");
                LoanEligibilityResponse response = loanService.loanEligibility(loanEligibilityRequest);
                System.out.println("RESPONSE::" + response.interestRate());
                ApiResponse<LoanEligibilityResponse> body = responseBuilder.success(request,
                                "Loan Eligibility success", response);

                return ResponseEntity.ok(body);
        }

        @PostMapping("/balance")
        @PreAuthorize("hasAuthority('mauritius.api.read')")
        @LogApiCall(value = "LoanBalanceAPI", shortName = ApiShortNames.CUSTOMER_LOAN_BALANCE)
        @Operation(summary = "Loan Balance", description = "Fetches the loan Balance for a given Policy Number.")
        @io.swagger.v3.oas.annotations.responses.ApiResponses(value = {
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Loan Eligibility Details successful"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid request payload"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Unauthorized request"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Forbidden - insufficient permissions"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error")
        })
        public ResponseEntity<ApiResponse<LoanBalanceResponse>> loanBalance(
                        @Valid @RequestBody LoanBalanceRequest loanBalanceRequest,
                        HttpServletRequest request) {

                MDC.put("apiName", "LoanBalanceAPI");
                LoanBalanceResponse response = loanService.loanBalance(loanBalanceRequest);
                System.out.println("RESPONSE::" + response.loanDetails().size());
                ApiResponse<LoanBalanceResponse> body = responseBuilder.success(request,
                                "Loan Balance success", response);

                return ResponseEntity.ok(body);
        }
}
