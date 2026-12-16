package com.api.elifeconnect.crypto.engine;

/**
 * Exception thrown when cryptographic operations (encryption, decryption, key unwrapping) fail.
 */
public class CryptoException extends RuntimeException {

    public CryptoException(String message) {
        super(message);
    }

    public CryptoException(String message, Throwable cause) {
        super(message, cause);
    }
}
