package com.api.elifeconnect.service.customer.impl;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.api.elifeconnect.Utility.WebClientUtil;
import com.api.elifeconnect.dto.customer.CustomerAuthenticationRequest;
import com.api.elifeconnect.dto.customer.CustomerAuthenticationResponse;
import com.api.elifeconnect.dto.customer.CustomerClaimsRequest;
import com.api.elifeconnect.dto.customer.CustomerClaimsResponse;
import com.api.elifeconnect.dto.customer.CustomerDetailsRequest;
import com.api.elifeconnect.dto.customer.CustomerDetailsResponse;
import com.api.elifeconnect.dto.customer.CustomerLookupRequest;
import com.api.elifeconnect.dto.customer.CustomerLookupResponse;
import com.api.elifeconnect.dto.customer.CustomerNationalIdAuthenticationRequest;
import com.api.elifeconnect.dto.customer.CustomerNationalIdAuthenticationResponse;
import com.api.elifeconnect.dto.customer.CustomerPoliciesRequest;
import com.api.elifeconnect.dto.customer.CustomerPoliciesResponse;
import com.api.elifeconnect.service.customer.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final WebClientUtil client;

    @Value("${elife.api.baseurl}")
    private String eLifeApiBaseUrl;

    @Value("${elife.api.customer.authentication.url}")
    private String eLifeApiCustomerAuthenticationUrl;

    @Value("${elife.api.customer.authentication.nationalid.url}")
    private String eLifeApiCustomerNationalIdAuthenticationUrl;

    @Value("${elife.api.customer.lookup.url}")
    private String eLifeApiCustomerLookUpUrl;

    @Value("${elife.api.customer.details.url}")
    private String eLifeApiCustomerDetailsUrl;

    @Value("${elife.api.customer.policies.url}")
    private String eLifeApiCustomerPoliciesUrl;

    @Value("${elife.api.customer.claims.url}")
    private String eLifeApiCustomerClaimUrl;

    public CustomerServiceImpl(WebClientUtil client) {
        this.client = client;
    }

    @Override
    public CustomerAuthenticationResponse customerAuthentication(CustomerAuthenticationRequest req) {
        String url = eLifeApiBaseUrl + eLifeApiCustomerAuthenticationUrl;
        System.out.println("URL::" + url);

        // Call WebClientUtil (reactive) and block for MVC
        return client.post(url, req, Map.of(), CustomerAuthenticationResponse.class)
                .block(); // convert Mono → object
    }

    @Override
    public CustomerNationalIdAuthenticationResponse customerNationalIdAuthentication(
            CustomerNationalIdAuthenticationRequest req) {
        String url = eLifeApiBaseUrl + eLifeApiCustomerNationalIdAuthenticationUrl;
        System.out.println("URL::" + url);

        return client.post(url, req, Map.of(), CustomerNationalIdAuthenticationResponse.class)
                .block();
    }

    @Override
    public CustomerLookupResponse customerLookUp(CustomerLookupRequest req) {
        String url = eLifeApiBaseUrl + eLifeApiCustomerLookUpUrl;
        System.out.println("URL::" + url);

        // Call WebClientUtil (reactive) and block for MVC
        return client.post(url, req, Map.of(), CustomerLookupResponse.class)
                .block(); // convert Mono → object
    }

    @Override
    public CustomerDetailsResponse customerDetails(CustomerDetailsRequest req) {
        String url = eLifeApiBaseUrl + eLifeApiCustomerDetailsUrl;
        System.out.println("URL::" + url);

        // Call WebClientUtil (reactive) and block for MVC
        return client.post(url, req, Map.of(), CustomerDetailsResponse.class)
                .block(); // convert Mono → object
    }

    @Override
    public CustomerPoliciesResponse customerPolicies(CustomerPoliciesRequest req) {
        String url = eLifeApiBaseUrl + eLifeApiCustomerPoliciesUrl;
        System.out.println("URL::" + url);

        // Call WebClientUtil (reactive) and block for MVC
        return client.post(url, req, Map.of(), CustomerPoliciesResponse.class)
                .block(); // convert Mono → object
    }

    @Override
    public CustomerClaimsResponse customerClaims(CustomerClaimsRequest req) {
        String url = eLifeApiBaseUrl + eLifeApiCustomerClaimUrl;
        System.out.println("URL::" + url);

        // Call WebClientUtil (reactive) and block for MVC
        return client.post(url, req, Map.of(), CustomerClaimsResponse.class)
                .block(); // convert Mono → object
    }
}
