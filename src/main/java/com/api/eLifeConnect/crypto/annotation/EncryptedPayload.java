package com.api.elifeconnect.crypto.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Indicates that an endpoint or controller class requires payload-level
 * request decryption and response encryption.
 *
 * <p>Can be applied at the type (class) level to encrypt all methods,
 * or at individual method level.</p>
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface EncryptedPayload {
    /**
     * Whether request decryption is required. Defaults to true.
     */
    boolean encryptRequest() default true;

    /**
     * Whether response encryption is required. Defaults to true.
     */
    boolean encryptResponse() default true;
}
