package com.api.elifeconnect.crypto.engine;

import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * High-performance authenticated symmetric encryption service using AES-256-GCM.
 *
 * <p>Specifications:
 * - Cipher: AES/GCM/NoPadding
 * - Key Size: 256 bits (32 bytes)
 * - IV Size: 96 bits (12 bytes, freshly generated via SecureRandom for every encryption)
 * - Tag Length: 128 bits (16 bytes)
 * </p>
 */
@Service
public class AesGcmCryptoService {

    private static final String ALGORITHM = "AES";
    private static final String CIPHER_TRANSFORMATION = "AES/GCM/NoPadding";
    private static final int GCM_IV_LENGTH_BYTES = 12; // 96 bits
    private static final int GCM_TAG_LENGTH_BITS = 128; // 16 bytes

    private final SecureRandom secureRandom = new SecureRandom();

    public record GcmResult(byte[] iv, byte[] ciphertext) {
        public String ivBase64() {
            return Base64.getEncoder().encodeToString(iv);
        }

        public String ciphertextBase64() {
            return Base64.getEncoder().encodeToString(ciphertext);
        }
    }

    /**
     * Generates a fresh cryptographically random 256-bit AES key.
     */
    public SecretKey generateKey() {
        try {
            KeyGenerator keyGen = KeyGenerator.getInstance(ALGORITHM);
            keyGen.init(256, secureRandom);
            return keyGen.generateKey();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("AES algorithm not supported by JRE", e);
        }
    }

    /**
     * Generates a fresh random 12-byte IV for GCM mode.
     */
    public byte[] generateIv() {
        byte[] iv = new byte[GCM_IV_LENGTH_BYTES];
        secureRandom.nextBytes(iv);
        return iv;
    }

    /**
     * Encrypts plaintext bytes using AES-256-GCM.
     *
     * @param plaintext raw unencrypted bytes
     * @param aesKey    256-bit AES secret key
     * @return GcmResult containing the generated IV and ciphertext + auth tag
     */
    public GcmResult encrypt(byte[] plaintext, byte[] aesKey) {
        byte[] iv = generateIv();
        try {
            Cipher cipher = Cipher.getInstance(CIPHER_TRANSFORMATION);
            SecretKeySpec keySpec = new SecretKeySpec(aesKey, ALGORITHM);
            GCMParameterSpec parameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH_BITS, iv);
            cipher.init(Cipher.ENCRYPT_MODE, keySpec, parameterSpec);
            byte[] ciphertext = cipher.doFinal(plaintext);
            return new GcmResult(iv, ciphertext);
        } catch (Exception e) {
            throw new CryptoException("Failed to encrypt payload with AES-GCM", e);
        }
    }

    /**
     * Decrypts AES-256-GCM ciphertext bytes.
     *
     * @param ciphertext raw ciphertext bytes including authentication tag
     * @param aesKey     256-bit AES secret key
     * @param iv         12-byte initialization vector
     * @return raw decrypted plaintext bytes
     */
    public byte[] decrypt(byte[] ciphertext, byte[] aesKey, byte[] iv) {
        try {
            Cipher cipher = Cipher.getInstance(CIPHER_TRANSFORMATION);
            SecretKeySpec keySpec = new SecretKeySpec(aesKey, ALGORITHM);
            GCMParameterSpec parameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH_BITS, iv);
            cipher.init(Cipher.DECRYPT_MODE, keySpec, parameterSpec);
            return cipher.doFinal(ciphertext);
        } catch (Exception e) {
            throw new CryptoException("Failed to decrypt payload or authentication tag verification failed", e);
        }
    }
}
