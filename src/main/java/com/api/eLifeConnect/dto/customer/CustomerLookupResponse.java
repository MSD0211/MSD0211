package com.api.elifeconnect.dto.customer;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response payload for customer lookup")
public record CustomerLookupResponse(
                @Schema(description = "Unique customer identifier", example = "C12345")
                String customerId,

                @Schema(description = "Registered mobile number of the customer", example = "0712345678")
                String registeredMobileNumber,

                @Schema(description = "Customer date of birth", example = "1985-06-15")
                String dateOfBirth,

                @Schema(description = "Indicates whether the customer is eligible", example = "true")
                Boolean eligible,

                @Schema(description = "Reason code explaining eligibility status", example = "ELIGIBLE")
                String reasonCode) {
}
