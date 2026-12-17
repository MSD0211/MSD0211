package com.api.elifeconnect.crypto;

import com.api.elifeconnect.crypto.config.CryptoProperties;
import com.api.elifeconnect.crypto.dto.EncryptedRequest;
import com.api.elifeconnect.crypto.dto.EncryptedResponse;
import com.api.elifeconnect.crypto.engine.AesGcmCryptoService;
import com.api.elifeconnect.crypto.engine.CryptoException;
import com.api.elifeconnect.crypto.engine.PayloadCryptoManager;
import com.api.elifeconnect.crypto.engine.RsaCryptoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CryptoEngineTest {

    private CryptoProperties cryptoProperties;
    private AesGcmCryptoService aesGcmCryptoService;
    private RsaCryptoService rsaCryptoService;
    private PayloadCryptoManager payloadCryptoManager;

    @BeforeEach
    void setUp() {
        cryptoProperties = new CryptoProperties();
        cryptoProperties.setEnabled(true);
        cryptoProperties.setMode("HYBRID");

        aesGcmCryptoService = new AesGcmCryptoService();

        rsaCryptoService = new RsaCryptoService(cryptoProperties);
        rsaCryptoService.init();

        payloadCryptoManager = new PayloadCryptoManager(cryptoProperties, aesGcmCryptoService, rsaCryptoService);
    }

    @Test
    @DisplayName("AES-GCM encrypt and decrypt round trip should return original plaintext")
    void testAesGcmRoundTrip() {
        String originalText = "{\"policyNo\":\"POL-100293\",\"amount\":15000.50}";
        byte[] plaintextBytes = originalText.getBytes(StandardCharsets.UTF_8);

        SecretKey secretKey = aesGcmCryptoService.generateKey();
        byte[] keyBytes = secretKey.getEncoded();

        AesGcmCryptoService.GcmResult result = aesGcmCryptoService.encrypt(plaintextBytes, keyBytes);

        assertThat(result.iv()).hasSize(12);
        assertThat(result.ciphertext()).isNotEmpty();

        byte[] decryptedBytes = aesGcmCryptoService.decrypt(result.ciphertext(), keyBytes, result.iv());
        String decryptedText = new String(decryptedBytes, StandardCharsets.UTF_8);

        assertThat(decryptedText).isEqualTo(originalText);
    }

    @Test
    @DisplayName("AES-GCM decryption should fail and throw CryptoException when ciphertext is tampered")
    void testAesGcmTamperDetection() {
        String originalText = "Sensitive insurance data";
        SecretKey secretKey = aesGcmCryptoService.generateKey();
        byte[] keyBytes = secretKey.getEncoded();

        AesGcmCryptoService.GcmResult result = aesGcmCryptoService.encrypt(originalText.getBytes(StandardCharsets.UTF_8), keyBytes);

        // Tamper with one byte of the ciphertext
        byte[] tamperedCiphertext = result.ciphertext().clone();
        tamperedCiphertext[0] ^= 0x55;

        assertThatThrownBy(() -> aesGcmCryptoService.decrypt(tamperedCiphertext, keyBytes, result.iv()))
                .isInstanceOf(CryptoException.class)
                .hasMessageContaining("Failed to decrypt payload or authentication tag verification failed");
    }

    @Test
    @DisplayName("RSA-OAEP-256 key wrapping and unwrapping round trip should recover exact AES session key")
    void testRsaKeyWrapping() {
        SecretKey secretKey = aesGcmCryptoService.generateKey();
        byte[] originalKeyBytes = secretKey.getEncoded();

        byte[] wrappedKeyBytes = rsaCryptoService.wrapAesKey(originalKeyBytes, rsaCryptoService.getServerPublicKey());
        byte[] unwrappedKeyBytes = rsaCryptoService.unwrapAesKey(wrappedKeyBytes);

        assertThat(unwrappedKeyBytes).isEqualTo(originalKeyBytes);
    }

    @Test
    @DisplayName("Full Hybrid Request-Response lifecycle round trip")
    void testFullHybridEncryptionLifecycle() {
        // --- 1. Client creates request ---
        String clientRequestJson = "{\"referenceId\":\"REF-9921\",\"schemeNumber\":\"SCH-001\"}";
        SecretKey clientEphemeralKey = aesGcmCryptoService.generateKey();

        // Encrypt AES key with server public key
        byte[] encryptedKeyBytes = rsaCryptoService.wrapAesKey(clientEphemeralKey.getEncoded(), rsaCryptoService.getServerPublicKey());

        // Encrypt payload with AES key
        AesGcmCryptoService.GcmResult encryptedPayload = aesGcmCryptoService.encrypt(
                clientRequestJson.getBytes(StandardCharsets.UTF_8),
                clientEphemeralKey.getEncoded()
        );

        EncryptedRequest requestEnvelope = new EncryptedRequest(
                "client-test-id",
                Base64.getEncoder().encodeToString(encryptedKeyBytes),
                encryptedPayload.ivBase64(),
                encryptedPayload.ciphertextBase64(),
                Instant.now().toEpochMilli()
        );

        // --- 2. Server decrypts request ---
        byte[] decryptedRequestBytes = payloadCryptoManager.decryptRequest(requestEnvelope);
        String serverReceivedJson = new String(decryptedRequestBytes, StandardCharsets.UTF_8);
        assertThat(serverReceivedJson).isEqualTo(clientRequestJson);

        // --- 3. Server encrypts response ---
        String serverResponseJson = "{\"status\":\"SUCCESS\",\"balance\":450000.00}";
        EncryptedResponse responseEnvelope = payloadCryptoManager.encryptResponse(
                serverResponseJson.getBytes(StandardCharsets.UTF_8)
        );

        assertThat(responseEnvelope.ciphertext()).isNotBlank();
        assertThat(responseEnvelope.iv()).isNotBlank();

        // --- 4. Client decrypts response with its session key ---
        byte[] clientDecryptedResponseBytes = aesGcmCryptoService.decrypt(
                Base64.getDecoder().decode(responseEnvelope.ciphertext()),
                clientEphemeralKey.getEncoded(),
                Base64.getDecoder().decode(responseEnvelope.iv())
        );

        String clientReceivedResponseJson = new String(clientDecryptedResponseBytes, StandardCharsets.UTF_8);
        assertThat(clientReceivedResponseJson).isEqualTo(serverResponseJson);
    }
}
