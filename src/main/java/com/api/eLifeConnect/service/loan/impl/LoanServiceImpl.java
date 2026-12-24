package com.api.elifeconnect.service.loan.impl;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.api.elifeconnect.dto.loan.LoanQuotationRequest;
import com.api.elifeconnect.service.loan.LoanService;
import com.api.elifeconnect.Utility.WebClientUtil;
import com.api.elifeconnect.dto.loan.LoanRepaymentLetterRequest;
import com.api.elifeconnect.dto.loan.LoanBalanceRequest;
import com.api.elifeconnect.dto.loan.LoanBalanceResponse;
import com.api.elifeconnect.dto.loan.LoanEligibilityRequest;
import com.api.elifeconnect.dto.loan.LoanEligibilityResponse;
import com.api.elifeconnect.dto.loan.LoanEnquiryRequest;
import com.api.elifeconnect.dto.loan.LoanEnquiryResponse;
import com.api.elifeconnect.dto.loan.LoanRepaymentRequest;
import com.api.elifeconnect.dto.loan.LoanRepaymentResponse;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class LoanServiceImpl implements LoanService {

    private final WebClientUtil client;

    @Value("${elife.api.baseurl}")
    private String eLifeApiBaseUrl;

    @Value("${elife.api.loan.quotation.url}")
    private String eLifeApiLoanQuotationUrl;

    @Value("${elife.api.loan.repayment.letter.url}")
    private String eLifeApiLoanRepaymentLetterUrl;

    @Value("${elife.api.loan.enquiry.url}")
    private String eLifeApiLoanEnquiryUrl;

    @Value("${elife.api.loan.repayment.online.url}")
    private String eLifeApiLoanRepaymentUrl;

    @Value("${elife.api.loan.eligibility.url}")
    private String eLifeApiLoanEligibilityUrl;

    @Value("${elife.api.loan.balance.url}")
    private String eLifeApiLoanBalanceUrl;

    public LoanServiceImpl(WebClientUtil client) {
        this.client = client;
    }

    @Override
    public byte[] generateLoanQuotation(LoanQuotationRequest loanQuotationRequest) {

        String url = eLifeApiBaseUrl + eLifeApiLoanQuotationUrl;
        log.error("URL::" + url);

        return client.downloadPdf(url, loanQuotationRequest, Map.of()).block();

    }

    @Override
    public byte[] generateLoanRepaymentLetter(LoanRepaymentLetterRequest loanRepaymentLetterRequest) {

        String url = eLifeApiBaseUrl + eLifeApiLoanRepaymentLetterUrl;
        log.error("URL::" + url);

        return client.downloadPdf(url, loanRepaymentLetterRequest, Map.of()).block();

    }

    @Override
    public LoanEnquiryResponse loanEnquiry(LoanEnquiryRequest req) {
        String url = eLifeApiBaseUrl + eLifeApiLoanEnquiryUrl;
        return client.post(url, req, Map.of(), LoanEnquiryResponse.class).block();
    }

    @Override
    public LoanRepaymentResponse loanRepayment(LoanRepaymentRequest req) {
        String url = eLifeApiBaseUrl + eLifeApiLoanRepaymentUrl;
        return client.post(url, req, Map.of(), LoanRepaymentResponse.class).block();
    }

    @Override
    public LoanEligibilityResponse loanEligibility(LoanEligibilityRequest req) {
        String url = eLifeApiBaseUrl + eLifeApiLoanEligibilityUrl;
        return client.post(url, req, Map.of(), LoanEligibilityResponse.class).block();
    }

    @Override
    public LoanBalanceResponse loanBalance(LoanBalanceRequest req) {
        String url = eLifeApiBaseUrl + eLifeApiLoanBalanceUrl;
        return client.post(url, req, Map.of(), LoanBalanceResponse.class).block();
    }

}
