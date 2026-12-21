package com.api.elifeconnect.dto.customer;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

@Schema(description = "Response payload containing a list of policies for a customer")
public record CustomerPoliciesResponse(
        @Schema(description = "Unique customer identifier", example = "C12345") String customerId,

        @Schema(description = "Full name of the customer", example = "Jane Doe") String customerName,

        @Schema(description = "List of policies associated with the customer") List<Policy> policies) {
}
