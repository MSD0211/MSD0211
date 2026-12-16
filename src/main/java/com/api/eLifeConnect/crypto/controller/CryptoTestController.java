package com.api.elifeconnect.crypto.controller;

import com.api.elifeconnect.crypto.annotation.EncryptedPayload;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

/**
 * Public test endpoint to verify request payload decryption and response payload encryption.
 */
@RestController
@RequestMapping("/api/public/crypto")
@Tag(name = "Security & Encryption", description = "Test and verification endpoints for payload encryption")
public class CryptoTestController {

    public record EchoRequest(
            @NotBlank(message = "message is required")
            String message,
            Integer code
    ) {}

    @PostMapping("/echo")
    @EncryptedPayload
    @Operation(summary = "Encrypted Echo Test", description = "Receives an EncryptedRequest, decrypts it into EchoRequest, and returns an EncryptedResponse.")
    public ResponseEntity<Map<String, Object>> echo(@Valid @RequestBody EchoRequest req) {
        return ResponseEntity.ok(Map.of(
                "status", "SUCCESS",
                "echoMessage", req.message(),
                "echoCode", req.code() != null ? req.code() : 0,
                "serverTime", Instant.now().toString()
        ));
    }
}
