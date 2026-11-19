package com.api.elifeconnect.dto.premium;

import java.time.LocalDateTime;

public record PremiumCalculationResponse(
        String dateBackInt,
        String totPrem,
        int httpStatus,
        String message,
        String instPrem,
        LocalDateTime timestamp) {
}