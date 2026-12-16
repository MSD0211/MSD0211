package com.api.elifeconnect.crypto.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Standard wire format for encrypted HTTP request payloads.
 */
@Schema(description = "Encrypted request payload envelope")
public record EncryptedRequest(
        @Schema(description = "Optional client or key identifier", example = "elife-client-web-01")
        String keyId,

        @Schema(description = "Base64-encoded ephemeral AES session key, encrypted with server's RSA public key (Hybrid mode)")
        String encryptedKey,

        @Schema(description = "Base64-encoded 96-bit (12-byte) initialization vector (IV)", example = "dGVzdC1pdi0xMi1ieXRlcw==")
        String iv,

        @Schema(description = "Base64-encoded AES-256-GCM ciphertext containing the encrypted JSON body and auth tag")
        String ciphertext,

        @Schema(description = "Epoch millisecond timestamp of request generation for anti-replay protection", example = "1793786400000")
        Long timestamp
) {}
