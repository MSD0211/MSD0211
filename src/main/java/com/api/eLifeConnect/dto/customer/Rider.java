package com.api.elifeconnect.dto.customer;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Policy rider benefit details")
public record Rider(
        @Schema(description = "Rider benefit code", example = "ADB") String riderCode,

        @Schema(description = "Rider sum assured amount", example = "250000.00") String sumAssured,

        @Schema(description = "Rider premium amount", example = "750.00") String premium) {
}
