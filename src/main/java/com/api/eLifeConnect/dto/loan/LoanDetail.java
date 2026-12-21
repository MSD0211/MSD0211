package com.api.elifeconnect.dto.loan;

public record LoanDetail(String policyNumber, String customerId, String statusCode, String sanctionDate,
                String sanctionAmount, String principalOutstanding, String interestOutstanding, Integer interestRate,
                String interestPaidThrough, String nextInterestDueDate, String repaidToDate) {
}
