package com.api.elifeconnect.dto.customer;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Customer bank account details")
public record BankDetails(
                @Schema(description = "Bank identifier code", example = "01") String bankCode,

                @Schema(description = "Name of the bank", example = "Kenya Commercial Bank") String bankName,

                @Schema(description = "Bank branch code", example = "01100") String branchCode,

                @Schema(description = "Name of the bank branch", example = "Moi Avenue Branch") String branchName,

                @Schema(description = "Masked bank account number", example = "XXXXXX7890") String accountNumberMasked) {
}
