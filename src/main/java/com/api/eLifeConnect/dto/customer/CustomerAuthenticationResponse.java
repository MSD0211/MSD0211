package com.api.elifeconnect.dto.customer;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response payload for customer authentication")
public record CustomerAuthenticationResponse(
                @Schema(description = "Authentication status", example = "SUCCESS") String status,

                @Schema(description = "Descriptive authentication response message", example = "Customer Authentication done") String message,

                @Schema(description = "Registered mobile number of the customer", example = "0712345678") String mobileNo,

                @Schema(description = "Registered email ID of the customer", example = "customer@example.com") String emailId) {
}