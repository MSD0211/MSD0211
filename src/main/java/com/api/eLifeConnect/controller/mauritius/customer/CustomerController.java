package com.api.elifeconnect.controller.mauritius.customer;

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
import com.api.elifeconnect.dto.customer.CustomerClaimsRequest;
import com.api.elifeconnect.dto.customer.CustomerClaimsResponse;
import com.api.elifeconnect.dto.customer.CustomerDetailsRequest;
import com.api.elifeconnect.dto.customer.CustomerDetailsResponse;
import com.api.elifeconnect.dto.customer.CustomerLookupRequest;
import com.api.elifeconnect.dto.customer.CustomerLookupResponse;
import com.api.elifeconnect.dto.customer.CustomerPoliciesRequest;
import com.api.elifeconnect.dto.customer.CustomerPoliciesResponse;
import com.api.elifeconnect.dto.premium.PremiumCalculationRequest;
import com.api.elifeconnect.dto.premium.PremiumCalculationResponse;
import com.api.elifeconnect.dto.premium.RenewalPremiumAdjustmentRequest;
import com.api.elifeconnect.dto.premium.RenewalPremiumAdjustmentResponse;
import com.api.elifeconnect.dto.premium.RenewalPremiumEnquiryRequest;
import com.api.elifeconnect.dto.premium.RenewalPremiumEnquiryResponse;
import com.api.elifeconnect.service.customer.CustomerService;
import com.api.elifeconnect.service.premium.PremiumService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController("mauritiusCustomerController")
@RequestMapping("/api/v1/mauritius/customer")
@Tag(name = "Premium Services", description = "Endpoints for Mauritius renewal premium enquiry and adjustment")
public class CustomerController {

        private final CustomerService customerService;
        private final ApiResponseBuilder responseBuilder;

        @Autowired
        public CustomerController(CustomerService customerService) {
                this.customerService = customerService;
                this.responseBuilder = new ApiResponseBuilder();
        }

        @PostMapping("/lookup")
        @PreAuthorize("hasAuthority('mauritius.api.read')")
        @LogApiCall(value = "CustomerLookupAPI", shortName = ApiShortNames.CUSTOMER_LOOKUP)
        @Operation(summary = "Customer Look Up", description = "Fetches the customer details for a given National Id.")
        @io.swagger.v3.oas.annotations.responses.ApiResponses(value = {
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Customer Lookup successful"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid request payload"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Unauthorized request"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Forbidden - insufficient permissions"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error")
        })
        public ResponseEntity<ApiResponse<CustomerLookupResponse>> customerLookup(
                        @Valid @RequestBody CustomerLookupRequest custLookupRequest,
                        HttpServletRequest request) {

                MDC.put("apiName", "CustomerLookupAPI");
                CustomerLookupResponse response = customerService.customerLookUp(custLookupRequest);
                System.out.println("RESPONSE::" + response.customerId());
                ApiResponse<CustomerLookupResponse> body = responseBuilder.success(request,
                                "Customer Look Up success", response);

                return ResponseEntity.ok(body);
        }

        @PostMapping("/details")
        @PreAuthorize("hasAuthority('mauritius.api.read')")
        @LogApiCall(value = "CustomerDetailsAPI", shortName = ApiShortNames.CUSTOMER_DETAILS)
        @Operation(summary = "Customer Details", description = "Fetches the customer details for a given Customer Id.")
        @io.swagger.v3.oas.annotations.responses.ApiResponses(value = {
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Customer Details successful"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid request payload"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Unauthorized request"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Forbidden - insufficient permissions"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error")
        })
        public ResponseEntity<ApiResponse<CustomerDetailsResponse>> customerDetails(
                        @Valid @RequestBody CustomerDetailsRequest custDetailsRequest,
                        HttpServletRequest request) {

                MDC.put("apiName", "CustomerDetailsAPI");
                CustomerDetailsResponse response = customerService.customerDetails(custDetailsRequest);
                System.out.println("RESPONSE::" + response.customerId());
                ApiResponse<CustomerDetailsResponse> body = responseBuilder.success(request,
                                "Customer Details success", response);

                return ResponseEntity.ok(body);
        }

        @PostMapping("/policies")
        @PreAuthorize("hasAuthority('mauritius.api.read')")
        @LogApiCall(value = "CustomerPoliciesAPI", shortName = ApiShortNames.CUSTOMER_POLICIES)
        @Operation(summary = "Customer Policies", description = "Fetches the customer policy details for a given Customer Id.")
        @io.swagger.v3.oas.annotations.responses.ApiResponses(value = {
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Customer Policy Details successful"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid request payload"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Unauthorized request"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Forbidden - insufficient permissions"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error")
        })
        public ResponseEntity<ApiResponse<CustomerPoliciesResponse>> customerPolicies(
                        @Valid @RequestBody CustomerPoliciesRequest custDetailsRequest,
                        HttpServletRequest request) {

                MDC.put("apiName", "CustomerPoliciesAPI");
                CustomerPoliciesResponse response = customerService.customerPolicies(custDetailsRequest);
                System.out.println("RESPONSE::" + response.customerId());
                ApiResponse<CustomerPoliciesResponse> body = responseBuilder.success(request,
                                "Customer Policies success", response);

                return ResponseEntity.ok(body);
        }

        @PostMapping("/claims")
        @PreAuthorize("hasAuthority('mauritius.api.read')")
        @LogApiCall(value = "CustomerClaimsAPI", shortName = ApiShortNames.CUSTOMER_CLAIM_DUES)
        @Operation(summary = "Customer Claims", description = "Fetches the customer policy details for a given Customer Id.")
        @io.swagger.v3.oas.annotations.responses.ApiResponses(value = {
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Customer Policy Details successful"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid request payload"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Unauthorized request"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Forbidden - insufficient permissions"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error")
        })
        public ResponseEntity<ApiResponse<CustomerClaimsResponse>> customerClaimsDues(
                        @Valid @RequestBody CustomerClaimsRequest custClaimDuesRequest,
                        HttpServletRequest request) {

                MDC.put("apiName", "CustomerClaimsAPI");
                CustomerClaimsResponse response = customerService.customerClaims(custClaimDuesRequest);
                System.out.println("RESPONSE::" + response.claimDetails().size());
                ApiResponse<CustomerClaimsResponse> body = responseBuilder.success(request,
                                "Customer Policies success", response);

                return ResponseEntity.ok(body);
        }

}
