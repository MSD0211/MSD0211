package com.api.elifeconnect.dto.customer;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Postal address details")
public record Address(
        @Schema(description = "Address line 1", example = "123 Kenyatta Avenue") String line1,

        @Schema(description = "Address line 2", example = "Suite 4B") String line2,

        @Schema(description = "Address line 3", example = "Westlands") String line3,

        @Schema(description = "City or town", example = "Nairobi") String city,

        @Schema(description = "Postal or ZIP code", example = "00100") String postalCode,

        @Schema(description = "ISO country code", example = "KE") String countryCode) {
    }


    
    