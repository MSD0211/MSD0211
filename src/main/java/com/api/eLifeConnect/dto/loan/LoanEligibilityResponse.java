package com.api.elifeconnect.dto.loan;

public record LoanEligibilityResponse(String policyNumber, Boolean eligible, String reasonCode,
                String maximumEligibleAmount, Integer interestRate) {
}
