package com.api.elifeconnect.crypto.advice;

import com.api.elifeconnect.crypto.annotation.EncryptedPayload;
import com.api.elifeconnect.crypto.annotation.SkipEncryption;
import com.api.elifeconnect.crypto.config.CryptoProperties;
import com.api.elifeconnect.crypto.dto.EncryptedRequest;
import com.api.elifeconnect.crypto.engine.PayloadCryptoManager;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.MethodParameter;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.RequestBodyAdviceAdapter;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;

/**
 * Intercepts incoming HTTP requests before Jackson unmarshaling.
 * Decrypts the EncryptedRequest envelope into raw plaintext JSON bytes,
 * allowing standard controller method signatures and @Valid annotations to function normally.
 */
@Slf4j
@ControllerAdvice
public class EncryptedRequestBodyAdvice extends RequestBodyAdviceAdapter {

    private final CryptoProperties cryptoProperties;
    private final PayloadCryptoManager payloadCryptoManager;
    private final ObjectMapper objectMapper;

    public EncryptedRequestBodyAdvice(CryptoProperties cryptoProperties,
                                     PayloadCryptoManager payloadCryptoManager,
                                     ObjectMapper objectMapper) {
        this.cryptoProperties = cryptoProperties;
        this.payloadCryptoManager = payloadCryptoManager;
        this.objectMapper = objectMapper;
    }

    @Override
    public boolean supports(MethodParameter methodParameter, Type targetType,
                            Class<? extends HttpMessageConverter<?>> converterType) {
        if (!cryptoProperties.isEnabled()) {
            return false;
        }

        // Do not intercept if already directly requesting EncryptedRequest
        if (targetType.equals(EncryptedRequest.class)) {
            return false;
        }

        // Check @SkipEncryption
        if (AnnotatedElementUtils.hasAnnotation(methodParameter.getMethod(), SkipEncryption.class)
                || AnnotatedElementUtils.hasAnnotation(methodParameter.getContainingClass(), SkipEncryption.class)) {
            return false;
        }

        // Check @EncryptedPayload
        EncryptedPayload methodAnnotation = AnnotatedElementUtils.findMergedAnnotation(methodParameter.getMethod(), EncryptedPayload.class);
        if (methodAnnotation != null) {
            return methodAnnotation.encryptRequest();
        }

        EncryptedPayload classAnnotation = AnnotatedElementUtils.findMergedAnnotation(methodParameter.getContainingClass(), EncryptedPayload.class);
        if (classAnnotation != null) {
            return classAnnotation.encryptRequest();
        }

        // Check global property
        return cryptoProperties.isAllEndpointsEnabled();
    }

    @Override
    public HttpInputMessage beforeBodyRead(HttpInputMessage inputMessage, MethodParameter parameter,
                                           Type targetType, Class<? extends HttpMessageConverter<?>> converterType) throws IOException {
        InputStream bodyStream = inputMessage.getBody();
        if (bodyStream == null) {
            return inputMessage;
        }

        byte[] rawBytes = bodyStream.readAllBytes();
        if (rawBytes.length == 0) {
            return inputMessage;
        }

        try {
            // Deserialize the outer EncryptedRequest envelope
            EncryptedRequest encryptedRequest = objectMapper.readValue(rawBytes, EncryptedRequest.class);

            // Decrypt payload into raw plaintext JSON bytes
            byte[] decryptedBytes = payloadCryptoManager.decryptRequest(encryptedRequest);

            log.debug("[Crypto] Successfully decrypted request body for parameter: {}", parameter.getParameterName());

            return new DecryptedHttpInputMessage(inputMessage.getHeaders(), decryptedBytes);

        } catch (Exception e) {
            log.error("[Crypto] Failed to decrypt incoming request envelope: {}", e.getMessage());
            throw new IOException("Failed to decrypt encrypted payload: " + e.getMessage(), e);
        }
    }

    private static class DecryptedHttpInputMessage implements HttpInputMessage {
        private final HttpHeaders headers;
        private final byte[] decryptedBytes;

        public DecryptedHttpInputMessage(HttpHeaders headers, byte[] decryptedBytes) {
            this.headers = headers;
            this.decryptedBytes = decryptedBytes;
        }

        @Override
        public InputStream getBody() {
            return new ByteArrayInputStream(decryptedBytes);
        }

        @Override
        public HttpHeaders getHeaders() {
            return headers;
        }
    }
}
