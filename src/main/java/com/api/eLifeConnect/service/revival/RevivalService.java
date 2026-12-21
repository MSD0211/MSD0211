package com.api.elifeconnect.service.revival;

import com.api.elifeconnect.dto.agent.RevivalQuotationResponse;
import com.api.elifeconnect.dto.policy.PolicyRevivalQuotationRequest;

public interface RevivalService {

    RevivalQuotationResponse fetchRevivalQuotation(PolicyRevivalQuotationRequest req);
}
