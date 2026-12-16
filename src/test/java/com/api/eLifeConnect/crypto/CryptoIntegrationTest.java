package com.api.elifeconnect.crypto;

import com.api.elifeconnect.crypto.dto.EncryptedRequest;
import com.api.elifeconnect.crypto.dto.EncryptedResponse;
import com.api.elifeconnect.crypto.engine.AesGcmCryptoService;
import com.api.elifeconnect.crypto.engine.RsaCryptoService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = {
        com.api.elifeconnect.ELifeConnectApplication.class,
        CryptoIntegrationTest.TestConfig.class
})
@AutoConfigureMockMvc
@ActiveProfiles("lanka-dev")
class CryptoIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private RsaCryptoService rsaCryptoService;

    @Autowired
    private AesGcmCryptoService aesGcmCryptoService;

    @Test
    @DisplayName("GET /api/public/crypto/public-key returns active server RSA public key")
    void testPublicKeyDiscovery() throws Exception {
        mockMvc.perform(get("/api/public/crypto/public-key"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.enabled").value(true))
                .andExpect(jsonPath("$.mode").value("HYBRID"))
                .andExpect(jsonPath("$.publicKeyBase64").isNotEmpty())
                .andExpect(jsonPath("$.publicKeyPem").isNotEmpty());
    }

    @Test
    @DisplayName("POST /api/public/crypto/echo successfully decrypts request and encrypts response")
    void testEncryptedEchoEndpoint() throws Exception {
        // 1. Client creates request JSON
        String plaintextBody = "{\"message\":\"Confidential insurance claim query\",\"code\":4021}";

        // 2. Client generates 256-bit AES session key
        SecretKey clientAesKey = aesGcmCryptoService.generateKey();

        // 3. Client encrypts AES key with server's RSA public key
        byte[] encryptedKeyBytes = rsaCryptoService.wrapAesKey(clientAesKey.getEncoded(), rsaCryptoService.getServerPublicKey());

        // 4. Client encrypts payload with AES-256-GCM
        AesGcmCryptoService.GcmResult encryptedPayload = aesGcmCryptoService.encrypt(
                plaintextBody.getBytes(StandardCharsets.UTF_8),
                clientAesKey.getEncoded()
        );

        // 5. Build EncryptedRequest envelope
        EncryptedRequest requestEnvelope = new EncryptedRequest(
                "client-test-device",
                Base64.getEncoder().encodeToString(encryptedKeyBytes),
                encryptedPayload.ivBase64(),
                encryptedPayload.ciphertextBase64(),
                Instant.now().toEpochMilli()
        );

        // 6. Perform HTTP POST with encrypted body
        MvcResult mvcResult = mockMvc.perform(post("/api/public/crypto/echo")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestEnvelope)))
                .andExpect(status().isOk())
                .andReturn();

        // 7. Parse response as EncryptedResponse envelope
        String responseContent = mvcResult.getResponse().getContentAsString();
        EncryptedResponse responseEnvelope = objectMapper.readValue(responseContent, EncryptedResponse.class);

        assertThat(responseEnvelope.ciphertext()).isNotBlank();
        assertThat(responseEnvelope.iv()).isNotBlank();

        // 8. Client decrypts response with its AES session key
        byte[] decryptedResponseBytes = aesGcmCryptoService.decrypt(
                Base64.getDecoder().decode(responseEnvelope.ciphertext()),
                clientAesKey.getEncoded(),
                Base64.getDecoder().decode(responseEnvelope.iv())
        );

        String decryptedResponseJson = new String(decryptedResponseBytes, StandardCharsets.UTF_8);
        JsonNode responseNode = objectMapper.readTree(decryptedResponseJson);

        assertThat(responseNode.get("status").asText()).isEqualTo("SUCCESS");
        assertThat(responseNode.get("echoMessage").asText()).isEqualTo("Confidential insurance claim query");
        assertThat(responseNode.get("echoCode").asInt()).isEqualTo(4021);
    }

    @TestConfiguration
    static class TestConfig {
        @Bean
        public ClientRegistrationRepository clientRegistrationRepository() {
            return mock(ClientRegistrationRepository.class);
        }

        @Bean
        public OAuth2AuthorizedClientService oAuth2AuthorizedClientService() {
            return mock(OAuth2AuthorizedClientService.class);
        }

        @Bean
        public JwtDecoder jwtDecoder() {
            return mock(JwtDecoder.class);
        }
    }
}
