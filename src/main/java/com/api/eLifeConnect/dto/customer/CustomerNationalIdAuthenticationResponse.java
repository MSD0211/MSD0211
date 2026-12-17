package com.api.elifeconnect.dto.customer;

public record CustomerNationalIdAuthenticationResponse(
        String status,
        String message,
        Integer clientId,
        String mobileNo,
        String emailId
        ) {}
