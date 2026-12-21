package com.api.elifeconnect.dto.customer;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request payload for retrieving customer policies")
public record CustomerPoliciesRequest(
                @Schema(description = "Unique reference number for tracing the request", example = "REF123456789") String referenceId,

                @Schema(description = "Unique customer identifier", example = "44097") String customerId) {
}
