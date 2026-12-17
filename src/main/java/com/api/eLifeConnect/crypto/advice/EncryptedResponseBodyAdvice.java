package com.api.elifeconnect.crypto.advice;

import com.api.elifeconnect.crypto.annotation.EncryptedPayload;
import com.api.elifeconnect.crypto.annotation.SkipEncryption;
import com.api.elifeconnect.crypto.config.CryptoProperties;
import com.api.elifeconnect.crypto.dto.EncryptedResponse;
import com.api.elifeconnect.crypto.engine.PayloadCryptoManager;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.MethodParameter;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

/**
 * Intercepts outbound HTTP responses and encrypts them into an EncryptedResponse envelope.
 */
@Slf4j
@ControllerAdvice
public class EncryptedResponseBodyAdvice implements ResponseBodyAdvice<Object> {

    private final CryptoProperties cryptoProperties;
    private final PayloadCryptoManager payloadCryptoManager;
    private final ObjectMapper objectMapper;

    public EncryptedResponseBodyAdvice(CryptoProperties cryptoProperties,
                                      PayloadCryptoManager payloadCryptoManager,
                                      ObjectMapper objectMapper) {
        this.cryptoProperties = cryptoProperties;
        this.payloadCryptoManager = payloadCryptoManager;
        this.objectMapper = objectMapper;
    }

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        if (!cryptoProperties.isEnabled()) {
            return false;
        }

        // Do not re-encrypt if already an EncryptedResponse or raw binary resource (e.g. PDF download)
        Class<?> paramType = returnType.getParameterType();
        if (EncryptedResponse.class.isAssignableFrom(paramType) || Resource.class.isAssignableFrom(paramType)) {
            return false;
        }

        // Check @SkipEncryption
        if (AnnotatedElementUtils.hasAnnotation(returnType.getMethod(), SkipEncryption.class)
                || AnnotatedElementUtils.hasAnnotation(returnType.getContainingClass(), SkipEncryption.class)) {
            return false;
        }

        // Check @EncryptedPayload
        EncryptedPayload methodAnnotation = AnnotatedElementUtils.findMergedAnnotation(returnType.getMethod(), EncryptedPayload.class);
        if (methodAnnotation != null) {
            return methodAnnotation.encryptResponse();
        }

        EncryptedPayload classAnnotation = AnnotatedElementUtils.findMergedAnnotation(returnType.getContainingClass(), EncryptedPayload.class);
        if (classAnnotation != null) {
            return classAnnotation.encryptResponse();
        }

        // Check global property
        return cryptoProperties.isAllEndpointsEnabled();
    }

    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType,
                                  Class<? extends HttpMessageConverter<?>> selectedConverterType,
                                  ServerHttpRequest request, ServerHttpResponse response) {
        if (body == null) {
            payloadCryptoManager.clearSessionKey();
            return null;
        }

        if (body instanceof EncryptedResponse) {
            payloadCryptoManager.clearSessionKey();
            return body;
        }

        // Do not intercept raw byte arrays (like PDF downloads) unless specifically structured
        if (body instanceof byte[]) {
            payloadCryptoManager.clearSessionKey();
            return body;
        }

        try {
            // Serialize plaintext body to JSON
            byte[] plaintextBytes = objectMapper.writeValueAsBytes(body);

            // Encrypt using AES-256-GCM
            EncryptedResponse encryptedResponse = payloadCryptoManager.encryptResponse(plaintextBytes);

            // Ensure JSON response content type
            response.getHeaders().setContentType(MediaType.APPLICATION_JSON);

            log.debug("[Crypto] Encrypted response successfully for: {}", request.getURI().getPath());

            return encryptedResponse;

        } catch (Exception e) {
            log.error("[Crypto] Failed to encrypt outbound response: {}", e.getMessage(), e);
            return body; // Fallback to raw body on unexpected encryption failure
        } finally {
            payloadCryptoManager.clearSessionKey();
        }
    }
}
