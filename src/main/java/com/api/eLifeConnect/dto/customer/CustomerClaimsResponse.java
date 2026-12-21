package com.api.elifeconnect.dto.customer;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

@Schema(description = "Response payload containing customer claim details")
public record CustomerClaimsResponse(
        @Schema(description = "List of claims associated with the customer") List<ClaimDetail> claimDetails) {
}
