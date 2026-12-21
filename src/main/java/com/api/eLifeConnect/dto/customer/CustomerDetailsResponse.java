package com.api.elifeconnect.dto.customer;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response payload containing customer profile, KYC, address, and bank details")
public record CustomerDetailsResponse(
                @Schema(description = "Unique customer identifier", example = "C12345")
                String customerId,

                @Schema(description = "Full name of the customer", example = "Jane Doe")
                String fullName,

                @Schema(description = "Customer salutation or title", example = "Ms.")
                String title,

                @Schema(description = "Gender of the customer", example = "F")
                String gender,

                @Schema(description = "Date of birth of the customer", example = "1985-06-15")
                String dateOfBirth,

                @Schema(description = "Masked national identification number", example = "****5678")
                String nationalIdMasked,

                @Schema(description = "Email address of the customer", example = "jane.doe@example.com")
                String email,

                @Schema(description = "Mobile number of the customer", example = "0712345678")
                String mobileNumber,

                @Schema(description = "Customer correspondence address")
                Address correspondenceAddress,

                @Schema(description = "Customer permanent address")
                Address permanentAddress,

                @Schema(description = "Customer bank account details")
                BankDetails bankDetails,

                @Schema(description = "Customer risk category", example = "LOW")
                String riskCategory,

                @Schema(description = "Customer risk rating", example = "1")
                String riskRating,

                @Schema(description = "KYC verification status code", example = "VERIFIED")
                String kycStatus,

                @Schema(description = "Human-readable KYC status description", example = "KYC documents verified")
                String kycStatusDescription,

                @Schema(description = "Date when KYC was last updated", example = "2026-01-15")
                String kycLastUpdatedOn,

                @Schema(description = "Next KYC review due date", example = "2027-01-15")
                String kycDueDate,

                @Schema(description = "Next scheduled risk assessment date", example = "2027-01-15")
                String nextRiskAssessmentDate) {
}
