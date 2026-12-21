package com.api.elifeconnect.dto.gp.scheme;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@JsonIgnoreProperties(ignoreUnknown = true)
public record PensionerPaymentRequest(
        @NotBlank(message = "Reference Id is required")
        @Size(max = 50, message = "Reference Id cannot exceed 50 characters")
        String referenceId,
        String referenceNo,
        @NotBlank(message = "Scheme Number is required")
        @Size(max = 32, message = "Scheme Number cannot exceed 32 characters")
        String schemeNumber,
        @NotBlank(message = "Member Id is required")
        @Size(max = 32, message = "Member Id cannot exceed 32 characters")
        String memberId,
        @Size(max = 20, message = "National Id cannot exceed 20 characters")
        String nationalId,
        @NotBlank(message = "Amount is required")
        String amount,
        @NotBlank(message = "Transaction Reference is required")
        @Size(max = 60, message = "Transaction Reference cannot exceed 60 characters")
        String transactionReference,
        String phone,
        String date
        ) {

}
