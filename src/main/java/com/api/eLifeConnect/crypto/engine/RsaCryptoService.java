package com.api.elifeconnect.crypto.engine;

import com.api.elifeconnect.crypto.config.CryptoProperties;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

/**
 * Asymmetric RSA key management and key-encapsulation service using RSA-OAEP-256.
 *
 * <p>Specifications:
 * - Transformation: RSA/ECB/OAEPWithSHA-256AndMGF1Padding
 * - Hash: SHA-256
 * - Mask Generation Function (MGF): MGF1 with SHA-256
 * - Key Length: 2048-bit minimum
 * </p>
 */
@Slf4j
@Service
public class RsaCryptoService {

    private static final String ALGORITHM = "RSA";
    private static final String TRANSFORMATION = "RSA/ECB/OAEPWithSHA-256AndMGF1Padding";
    private static final OAEPParameterSpec OAEP_SPEC = new OAEPParameterSpec(
            "SHA-256",
            "MGF1",
            MGF1ParameterSpec.SHA256,
            PSource.PSpecified.DEFAULT
    );

    private final CryptoProperties cryptoProperties;
    private KeyPair serverKeyPair;

    public RsaCryptoService(CryptoProperties cryptoProperties) {
        this.cryptoProperties = cryptoProperties;
    }

    @PostConstruct
    public void init() {
        if (!cryptoProperties.isEnabled()) {
            return;
        }

        try {
            if (cryptoProperties.getRsaPrivateKey() != null && !cryptoProperties.getRsaPrivateKey().isBlank()) {
                // Load provided keys
                PrivateKey privateKey = parsePrivateKey(cryptoProperties.getRsaPrivateKey());
                PublicKey publicKey = (cryptoProperties.getRsaPublicKey() != null && !cryptoProperties.getRsaPublicKey().isBlank())
                        ? parsePublicKey(cryptoProperties.getRsaPublicKey())
                        : null;
                this.serverKeyPair = new KeyPair(publicKey, privateKey);
                log.info("[Crypto] Loaded configured RSA keypair successfully.");
            } else {
                // Auto-generate fresh 2048-bit RSA keypair on startup
                KeyPairGenerator kpg = KeyPairGenerator.getInstance(ALGORITHM);
                kpg.initialize(2048, new SecureRandom());
                this.serverKeyPair = kpg.generateKeyPair();
                log.info("[Crypto] Auto-generated fresh 2048-bit RSA keypair for Hybrid encryption.");
            }
        } catch (Exception e) {
            log.error("[Crypto] Failed to initialize RSA keys: {}", e.getMessage(), e);
            throw new CryptoException("Failed to initialize RSA key manager", e);
        }
    }

    /**
     * Unwraps / decrypts an ephemeral AES session key using the server's RSA private key.
     *
     * @param encryptedKeyBytes RSA-encrypted key bytes
     * @return raw 256-bit AES secret key bytes
     */
    public byte[] unwrapAesKey(byte[] encryptedKeyBytes) {
        if (serverKeyPair == null || serverKeyPair.getPrivate() == null) {
            throw new CryptoException("Server RSA private key is not initialized");
        }

        try {
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(Cipher.DECRYPT_MODE, serverKeyPair.getPrivate(), OAEP_SPEC);
            return cipher.doFinal(encryptedKeyBytes);
        } catch (Exception e) {
            throw new CryptoException("Failed to unwrap ephemeral AES session key via RSA-OAEP", e);
        }
    }

    /**
     * Wraps / encrypts an AES key using a target public key (e.g. client public key or server public key).
     *
     * @param aesKey    raw AES key bytes
     * @param publicKey target RSA public key
     * @return RSA-OAEP encrypted key bytes
     */
    public byte[] wrapAesKey(byte[] aesKey, PublicKey publicKey) {
        try {
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(Cipher.ENCRYPT_MODE, publicKey, OAEP_SPEC);
            return cipher.doFinal(aesKey);
        } catch (Exception e) {
            throw new CryptoException("Failed to wrap AES key with RSA-OAEP", e);
        }
    }

    /**
     * Returns the server's public key in standard Base64 DER encoding.
     */
    public String getServerPublicKeyBase64() {
        if (serverKeyPair == null || serverKeyPair.getPublic() == null) {
            return null;
        }
        return Base64.getEncoder().encodeToString(serverKeyPair.getPublic().getEncoded());
    }

    /**
     * Returns the server's public key in PEM format.
     */
    public String getServerPublicKeyPem() {
        String base64 = getServerPublicKeyBase64();
        if (base64 == null) return null;
        return "-----BEGIN PUBLIC KEY-----\n" +
                base64.replaceAll("(.{64})", "$1\n") +
                "\n-----END PUBLIC KEY-----\n";
    }

    public PublicKey getServerPublicKey() {
        return serverKeyPair != null ? serverKeyPair.getPublic() : null;
    }

    public PrivateKey getServerPrivateKey() {
        return serverKeyPair != null ? serverKeyPair.getPrivate() : null;
    }

    private PrivateKey parsePrivateKey(String pemOrBase64) throws Exception {
        String cleaned = cleanKeyString(pemOrBase64);
        byte[] encoded = Base64.getDecoder().decode(cleaned);
        PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(encoded);
        KeyFactory kf = KeyFactory.getInstance(ALGORITHM);
        return kf.generatePrivate(keySpec);
    }

    private PublicKey parsePublicKey(String pemOrBase64) throws Exception {
        String cleaned = cleanKeyString(pemOrBase64);
        byte[] encoded = Base64.getDecoder().decode(cleaned);
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(encoded);
        KeyFactory kf = KeyFactory.getInstance(ALGORITHM);
        return kf.generatePublic(keySpec);
    }

    private String cleanKeyString(String key) {
        return key.replace("-----BEGIN PRIVATE KEY-----", "")
                .replace("-----END PRIVATE KEY-----", "")
                .replace("-----BEGIN RSA PRIVATE KEY-----", "")
                .replace("-----END RSA PRIVATE KEY-----", "")
                .replace("-----BEGIN PUBLIC KEY-----", "")
                .replace("-----END PUBLIC KEY-----", "")
                .replace("-----BEGIN RSA PUBLIC KEY-----", "")
                .replace("-----END RSA PUBLIC KEY-----", "")
                .replaceAll("\\s+", "");
    }
}
