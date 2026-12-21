package com.api.elifeconnect.service.customer;

import com.api.elifeconnect.dto.customer.CustomerAuthenticationRequest;
import com.api.elifeconnect.dto.customer.CustomerAuthenticationResponse;
import com.api.elifeconnect.dto.customer.CustomerNationalIdAuthenticationRequest;
import com.api.elifeconnect.dto.customer.CustomerNationalIdAuthenticationResponse;

public interface CustomerAuthenticationService {

    CustomerAuthenticationResponse customerAuthentication(CustomerAuthenticationRequest req);

    CustomerNationalIdAuthenticationResponse customerNationalIdAuthentication(CustomerNationalIdAuthenticationRequest req);

}
