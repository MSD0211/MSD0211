package com.api.elifeconnect.crypto.engine;

import com.api.elifeconnect.crypto.config.CryptoProperties;
import com.api.elifeconnect.crypto.dto.EncryptedRequest;
import com.api.elifeconnect.crypto.dto.EncryptedResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Base64;

/**
 * High-level coordinator for decrypting inbound request envelopes and
 * encrypting outbound response envelopes.
 */
@Slf4j
@Component
public class PayloadCryptoManager {

    private static final ThreadLocal<byte[]> REQUEST_SESSION_KEY = new ThreadLocal<>();

    private final CryptoProperties cryptoProperties;
    private final AesGcmCryptoService aesGcmCryptoService;
    private final RsaCryptoService rsaCryptoService;

    public PayloadCryptoManager(CryptoProperties cryptoProperties,
                                AesGcmCryptoService aesGcmCryptoService,
                                RsaCryptoService rsaCryptoService) {
        this.cryptoProperties = cryptoProperties;
        this.aesGcmCryptoService = aesGcmCryptoService;
        this.rsaCryptoService = rsaCryptoService;
    }

    /**
     * Decrypts an incoming EncryptedRequest envelope into raw plaintext JSON bytes.
     *
     * @param request envelope containing IV, ciphertext, and optional encrypted session key
     * @return raw decrypted JSON bytes
     */
    public byte[] decryptRequest(EncryptedRequest request) {
        if (request == null) {
            throw new CryptoException("EncryptedRequest payload envelope cannot be null");
        }

        // 1. Anti-Replay Timestamp Validation
        if (cryptoProperties.isValidateTimestamp() && request.timestamp() != null) {
            long now = Instant.now().toEpochMilli();
            long diffSeconds = Math.abs(now - request.timestamp()) / 1000;
            if (diffSeconds > cryptoProperties.getMaxClockSkewSeconds()) {
                throw new CryptoException("Request rejected: timestamp outside allowed replay window (" + diffSeconds + "s)");
            }
        }

        // 2. Resolve AES Key
        byte[] aesKey = resolveAesKey(request);

        // Save session key in ThreadLocal so the corresponding response can be encrypted with the same key
        REQUEST_SESSION_KEY.set(aesKey);

        // 3. Decode IV and Ciphertext
        if (request.iv() == null || request.iv().isBlank()) {
            throw new CryptoException("Missing initialization vector (iv) in encrypted request");
        }
        if (request.ciphertext() == null || request.ciphertext().isBlank()) {
            throw new CryptoException("Missing ciphertext in encrypted request");
        }

        byte[] iv = Base64.getDecoder().decode(request.iv());
        byte[] ciphertext = Base64.getDecoder().decode(request.ciphertext());

        // 4. Authenticated AES-GCM Decryption
        return aesGcmCryptoService.decrypt(ciphertext, aesKey, iv);
    }

    /**
     * Encrypts outgoing response plaintext bytes into an EncryptedResponse envelope.
     *
     * @param plaintextBytes raw serialized response bytes (e.g. JSON)
     * @return EncryptedResponse wire format envelope
     */
    public EncryptedResponse encryptResponse(byte[] plaintextBytes) {
        byte[] aesKey = REQUEST_SESSION_KEY.get();
        if (aesKey == null) {
            // If request did not carry a session key (e.g. GET request with no body, or PSK mode)
            aesKey = getFallbackKey();
        }

        AesGcmCryptoService.GcmResult result = aesGcmCryptoService.encrypt(plaintextBytes, aesKey);

        return new EncryptedResponse(
                "elife-server-v1",
                null,
                result.ivBase64(),
                result.ciphertextBase64(),
                Instant.now().toEpochMilli()
        );
    }

    /**
     * Cleans up the ThreadLocal session key after response processing completes.
     */
    public void clearSessionKey() {
        REQUEST_SESSION_KEY.remove();
    }

    private byte[] resolveAesKey(EncryptedRequest request) {
        String mode = cryptoProperties.getMode();

        if ("HYBRID".equalsIgnoreCase(mode) && request.encryptedKey() != null && !request.encryptedKey().isBlank()) {
            byte[] encryptedKeyBytes = Base64.getDecoder().decode(request.encryptedKey());
            return rsaCryptoService.unwrapAesKey(encryptedKeyBytes);
        }

        // Pre-shared symmetric key fallback
        return getFallbackKey();
    }

    private byte[] getFallbackKey() {
        String pskBase64 = cryptoProperties.getDefaultPsk();
        if (pskBase64 == null || pskBase64.isBlank()) {
            throw new CryptoException("No pre-shared key (PSK) configured in elife.crypto.default-psk");
        }
        return Base64.getDecoder().decode(pskBase64);
    }
}
