package com.api.elifeconnect.crypto.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "elife.crypto")
public class CryptoProperties {

    /**
     * Master toggle for payload encryption and decryption.
     * When false, all advice interceptors pass payloads through unencrypted.
     */
    private boolean enabled = true;

    /**
     * When true, all REST endpoints are encrypted by default unless marked with @SkipEncryption.
     * When false, only endpoints or controllers marked with @EncryptedPayload are encrypted.
     */
    private boolean allEndpointsEnabled = false;

    /**
     * Cryptographic mode: "HYBRID" (RSA-OAEP-256 session key exchange + AES-256-GCM)
     * or "PSK" (Pre-shared symmetric AES-256-GCM key).
     */
    private String mode = "HYBRID";

    /**
     * Base64-encoded 256-bit AES key for PSK mode.
     * Default fallback provided for dev/testing.
     */
    private String defaultPsk = "A3t9bKzX8Lp2QvW1mN4rT6yU8iO0pS2dF4gH6jK8lZ0=";

    /**
     * Optional RSA private key in PEM format or classpath/file path.
     * If blank, an ephemeral 2048-bit RSA keypair is generated automatically on startup.
     */
    private String rsaPrivateKey = "";

    /**
     * Optional RSA public key in PEM format.
     */
    private String rsaPublicKey = "";

    /**
     * Whether to enforce request timestamp replay window validation.
     */
    private boolean validateTimestamp = false;

    /**
     * Maximum allowed clock skew for request timestamps in seconds.
     */
    private long maxClockSkewSeconds = 300;

    // Getters and Setters

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isAllEndpointsEnabled() {
        return allEndpointsEnabled;
    }

    public void setAllEndpointsEnabled(boolean allEndpointsEnabled) {
        this.allEndpointsEnabled = allEndpointsEnabled;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getDefaultPsk() {
        return defaultPsk;
    }

    public void setDefaultPsk(String defaultPsk) {
        this.defaultPsk = defaultPsk;
    }

    public String getRsaPrivateKey() {
        return rsaPrivateKey;
    }

    public void setRsaPrivateKey(String rsaPrivateKey) {
        this.rsaPrivateKey = rsaPrivateKey;
    }

    public String getRsaPublicKey() {
        return rsaPublicKey;
    }

    public void setRsaPublicKey(String rsaPublicKey) {
        this.rsaPublicKey = rsaPublicKey;
    }

    public boolean isValidateTimestamp() {
        return validateTimestamp;
    }

    public void setValidateTimestamp(boolean validateTimestamp) {
        this.validateTimestamp = validateTimestamp;
    }

    public long getMaxClockSkewSeconds() {
        return maxClockSkewSeconds;
    }

    public void setMaxClockSkewSeconds(long maxClockSkewSeconds) {
        this.maxClockSkewSeconds = maxClockSkewSeconds;
    }
}
