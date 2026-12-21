package com.api.elifeconnect.dto.agent;

import com.api.elifeconnect.dto.policy.PolicyRevivalQuotationResponse;

public record RevivalQuotationResponse(
        PolicyRevivalQuotationResponse revivalDetails,
        String message
        ) {

}
