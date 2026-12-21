package com.api.elifeconnect.dto.customer;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Policy nominee details")
public record Nominee(
                @Schema(description = "Unique nominee identifier", example = "NOM001") String nomineeId,

                @Schema(description = "Full name of the nominee", example = "John Doe") String name,

                @Schema(description = "Relationship code of the nominee to the life assured", example = "SPOUSE") String relationshipCode,

                @Schema(description = "Date of birth of the nominee", example = "1988-03-22") String dateOfBirth,

                @Schema(description = "Benefit share percentage allocated to the nominee", example = "100") Integer sharePercentage,

                @Schema(description = "Indicates whether the nominee is a minor", example = "false") Boolean isMinor,

                @Schema(description = "Full name of the appointee if the nominee is a minor", example = "Mary Doe") String appointeeName,

                @Schema(description = "Relationship of the appointee to the minor nominee", example = "MOTHER") String appointeeRelationship) {
}
