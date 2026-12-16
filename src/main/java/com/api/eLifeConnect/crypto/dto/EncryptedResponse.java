package com.api.elifeconnect.crypto.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Standard wire format for encrypted HTTP response payloads.
 */
@Schema(description = "Encrypted response payload envelope")
public record EncryptedResponse(
        @Schema(description = "Key or server version identifier", example = "elife-server-v1")
        String keyId,

        @Schema(description = "Optional encrypted key if client-bound public key encryption is used")
        String encryptedKey,

        @Schema(description = "Base64-encoded 96-bit (12-byte) initialization vector (IV)")
        String iv,

        @Schema(description = "Base64-encoded AES-256-GCM ciphertext containing the encrypted response JSON and auth tag")
        String ciphertext,

        @Schema(description = "Epoch millisecond timestamp of response creation", example = "1793786400120")
        Long timestamp
) {}
