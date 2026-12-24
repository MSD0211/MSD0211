package com.api.elifeconnect.dto.loan;

import jakarta.validation.constraints.*;

public record LoanEnquiryRequest(
                @NotBlank(message = "referenceId is required") @Size(max = 30, message = "referenceId should be less than 30 characters") String referenceNo,

                @NotBlank(message = "policyNumber is required") @Size(max = 9, message = "referenceId should be less than 9 characters") String policyNumber) {
}
