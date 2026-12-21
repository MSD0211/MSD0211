package com.api.elifeconnect.dto.gp.scheme;

public record PensionerPaymentResponse(
        String status,
        String schemeId,
        String schemeName,
        String memberId,
        String policyNumber,
        String memberName,
        Double amount,
        String allocatedFund,
        String transactionNumber,
        String depositReceiptNumber,
        String adjustmentNumber,
        String transactionReference,
        String transactionDate,
        String message
        ) {

}
