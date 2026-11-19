package com.api.elifeconnect.dto.premium;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record PremiumCalculationRequest(

        @NotBlank(message = "referenceId is required") @Size(max = 30) @Schema(description = "Unique reference ID for tracing the request", example = "REF123456789") String referenceId,

        @NotBlank(message = "Gender is mandatory") @Size(max = 1) @Pattern(regexp = "M|F") String gender,

        @NotBlank(message = "Plan is mandatory") @Size(max = 3) String plan,

        @NotBlank(message = "Age is mandatory") @Size(max = 3) String age,

        @NotBlank(message = "Policy term is mandatory") @Size(max = 3) String polTerm,

        @NotBlank(message = "Premium payment term is mandatory") @Size(max = 3) String ppTerm,

        @NotBlank(message = "Policy mode is mandatory") @Size(max = 1) @Pattern(regexp = "N|M|Q|H|Y") String polMode,

        @NotBlank(message = "DOC is mandatory") @Size(min = 10, max = 10) @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$") String doc,

        @NotBlank(message = "Sum assured is mandatory") @Size(max = 15) String sa,

        @Size(max = 15) String abSa,

        @Size(max = 15) String trSa,

        @Size(max = 3) String age2,

        @Size(max = 15) String abSa2,

        @NotBlank(message = "PWB flag is mandatory") @Size(max = 1) String pwbFlag,

        @Size(max = 3) String propAge,

        @Size(max = 15) String pprTrSa,

        @Size(max = 15) String cirSa,

        @NotBlank(message = "Premium option is mandatory") @Size(max = 1) String premiumOption,

        @Size(max = 15) String scbSa,

        @Size(max = 15) String hcbSa,

        @Size(min = 10, max = 10) @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$") String rdrDob,

        @Size(max = 15) String lf2CirSa,

        @Size(max = 1) @Pattern(regexp = "M|F|^$") String propGender

) {

    public PremiumCalculationRequest {
        abSa = abSa == null ? "0" : abSa;
        trSa = trSa == null ? "0" : trSa;
        abSa2 = abSa2 == null ? "0" : abSa2;
        pwbFlag = pwbFlag == null ? "N" : pwbFlag;
        pprTrSa = pprTrSa == null ? "0" : pprTrSa;
        cirSa = cirSa == null ? "0" : cirSa;
        premiumOption = premiumOption == null ? "0" : premiumOption;
        scbSa = scbSa == null ? "0" : scbSa;
        hcbSa = hcbSa == null ? "0" : hcbSa;
        lf2CirSa = lf2CirSa == null ? "0" : lf2CirSa;
    }
}
