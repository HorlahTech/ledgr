package com.awolumate.ledgr;

// For MockMvc's post() and status()
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.client.RestClient;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import dasniko.testcontainers.keycloak.KeycloakContainer;

@AutoConfigureMockMvc
@SpringBootTest
@Testcontainers
@Import(PostgressContainer.class)
class KeycloakIntegrationTest {
    @Autowired
    private MockMvc mockMvc;
    @Container
    static KeycloakContainer keycloak = new KeycloakContainer("quay.io/keycloak/keycloak:26.8.2")
            .withRealmImportFile("realm/realm-export.json");

    @DynamicPropertySource
    static void keycloakProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.security.oauth2.resourceserver.jwt.issuer-uri",
                () -> keycloak.getAuthServerUrl() + "/realms/ledgr-realm");
    }

    String token;

    @BeforeEach
    void setUser() {
        token = obtainToken("john", "john");
    }

    @Test
    void testProtectedEndpoint() throws Exception {

        mockMvc.perform(get("/customer")
                .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    private String obtainToken(String username, String password) {
        Map<String, String> formData = new HashMap<>();
        formData.put("grant_type", "password");
        formData.put("client_id", "ledgr-app");
        formData.put("client_secret", "test-secret");
        formData.put("username", username);
        formData.put("password", password);

        Map<?, ?> response = RestClient.create(keycloak.getAuthServerUrl()
                + "/realms/ledgr-realm/protocol/openid-connect/token")
                .post()
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(formData)
                .retrieve()
                .body(Map.class);

        // .jsonPath().getString("access_token");
        return (String) response.get("access_token");
    }
}
