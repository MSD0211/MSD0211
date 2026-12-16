package com.api.elifeconnect.crypto.controller;

import com.api.elifeconnect.crypto.annotation.SkipEncryption;
import com.api.elifeconnect.crypto.config.CryptoProperties;
import com.api.elifeconnect.crypto.engine.RsaCryptoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Public discovery endpoint allowing mobile, web, and partner clients to retrieve
 * the server's public RSA key and encryption capabilities.
 */
@RestController
@RequestMapping("/api/public/crypto")
@Tag(name = "Security & Encryption", description = "Public key discovery for payload-level end-to-end encryption")
@SkipEncryption(reason = "Public key discovery endpoint must be plaintext")
public class CryptoKeyController {

    private final CryptoProperties cryptoProperties;
    private final RsaCryptoService rsaCryptoService;

    public CryptoKeyController(CryptoProperties cryptoProperties, RsaCryptoService rsaCryptoService) {
        this.cryptoProperties = cryptoProperties;
        this.rsaCryptoService = rsaCryptoService;
    }

    @GetMapping("/public-key")
    @Operation(summary = "Get Server RSA Public Key", description = "Provides the server's RSA-OAEP public key in PEM and Base64 format for client-side request encryption.")
    public ResponseEntity<Map<String, Object>> getPublicKey() {
        return ResponseEntity.ok(Map.of(
                "enabled", cryptoProperties.isEnabled(),
                "mode", cryptoProperties.getMode(),
                "algorithm", "RSA-OAEP-256 + AES-256-GCM",
                "keyId", "elife-server-v1",
                "publicKeyBase64", rsaCryptoService.getServerPublicKeyBase64() != null ? rsaCryptoService.getServerPublicKeyBase64() : "",
                "publicKeyPem", rsaCryptoService.getServerPublicKeyPem() != null ? rsaCryptoService.getServerPublicKeyPem() : ""
        ));
    }
}
