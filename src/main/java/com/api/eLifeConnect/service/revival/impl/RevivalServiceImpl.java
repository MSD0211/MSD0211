package com.api.elifeconnect.service.revival.impl;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.api.elifeconnect.Utility.WebClientUtil;
import com.api.elifeconnect.dto.agent.RevivalQuotationResponse;
import com.api.elifeconnect.dto.policy.PolicyRevivalQuotationRequest;
import com.api.elifeconnect.service.revival.RevivalService;

@Service
public class RevivalServiceImpl implements RevivalService {

    private final WebClientUtil client;

    @Value("${elife.api.baseurl}")
    private String eLifeApiBaseUrl;

    @Value("${elife.api.revival.quotation.url:/api/v1/agent/revivalquotation}")
    private String eLifeApiRevivalQuotationUrl;

    public RevivalServiceImpl(WebClientUtil client) {
        this.client = client;
    }

    @Override
    public RevivalQuotationResponse fetchRevivalQuotation(PolicyRevivalQuotationRequest req) {
        String url = eLifeApiBaseUrl + eLifeApiRevivalQuotationUrl;
        System.out.println("REQUEST REFERENCE ID::" + req.referenceNo());
        System.out.println("URL::" + url);

        return client.post(url, req, Map.of(), RevivalQuotationResponse.class)
                .block();
    }

}
