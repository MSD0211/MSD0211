package com.api.elifeconnect.dto.loan;

import java.util.List;

public record LoanBalanceResponse(List<LoanDetail> loanDetails) {
}
