package com.api.elifeconnect.service.customer;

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

public interface CustomerService {

    CustomerAuthenticationResponse customerAuthentication(CustomerAuthenticationRequest req);

    CustomerNationalIdAuthenticationResponse customerNationalIdAuthentication(CustomerNationalIdAuthenticationRequest req);

    CustomerLookupResponse customerLookUp(CustomerLookupRequest req);

    CustomerDetailsResponse customerDetails(CustomerDetailsRequest req);

    CustomerPoliciesResponse customerPolicies(CustomerPoliciesRequest req);

    CustomerClaimsResponse customerClaims(CustomerClaimsRequest req);
}
