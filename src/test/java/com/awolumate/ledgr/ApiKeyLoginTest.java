package com.awolumate.ledgr;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt; // fakes a Keycloak (JWT) login
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.RequestPostProcessor;

import com.jayway.jsonpath.JsonPath;

@SpringBootTest

@AutoConfigureMockMvc

@Import(PostgressContainer.class)
class ApiKeyLoginTest {

    @Autowired
    MockMvc mvc;

    @Autowired
    JdbcTemplate jdbc;

 
    private static final String CUSTOMER = """
            {"name":"Ada","email":"ada@example.com","phone":"+447911123456"}
            """;

    @Test
    void keyCanListItsOwnCustomers() throws Exception {

        UUID tenant = newTenant();

        newCustomer(tenant);

        String apiKey = newKey(tenant);


        mvc.perform(get("/customer").with(key(apiKey)))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.data.length()").value(1));
    }

   
    @Test
    void keyCanCreateACustomer() throws Exception {

        String apiKey = newKey(newTenant());


        mvc.perform(post("/customer").with(key(apiKey))

                .contentType(MediaType.APPLICATION_JSON)

                .content(CUSTOMER))

                .andExpect(status().isCreated());
    }


    @Test
    void keyCannotSeeAnotherTenantsCustomer() throws Exception {

        String keyOfA = newKey(newTenant());

        String customerOfB = newCustomer(newTenant());


        mvc.perform(get("/customer/" + customerOfB).with(key(keyOfA)))

                .andExpect(status().isNotFound());


        mvc.perform(get("/customer").with(key(keyOfA)))

                .andExpect(jsonPath("$.data.length()").value(0));
    }


    @Test
    void keyCannotMakeMoreKeys() throws Exception {
        // A tenant gets a key.
        String apiKey = newKey(newTenant());


        mvc.perform(post("/apikey").with(key(apiKey)))
                 .andExpect(status().isForbidden());
    }


    @Test
    void revokedKeyIsRejected() throws Exception {

        UUID tenant = newTenant();

        String apiKey = newKey(tenant);


        mvc.perform(delete("/apikey/" + apiKey.substring(0, 6)).with(owner(tenant)))
                // ...204 No Content = revoked.
                .andExpect(status().isNoContent());

        // The same key tries to list customers...
        mvc.perform(get("/customer").with(key(apiKey)))
                // ...401 Unauthorized = "I don't accept who you say you are".
                // The filter sees revoked_at is set and refuses the key.
                .andExpect(status().isUnauthorized());
    }

    // Knowing the prefix is not enough: the whole key must match.
    @Test
    void wrongSecretIsRejected() throws Exception {
        // A tenant gets a real key.
        String apiKey = newKey(newTenant());
        // Keep the real 6-character prefix, replace the rest with "x"s (same length).
        String samePrefixWrongSecret = apiKey.substring(0, 6) + "x".repeat(apiKey.length() - 6);

        // Send the fake key: the prefix still finds the row in the database...
        mvc.perform(get("/customer").with(key(samePrefixWrongSecret)))
                // ...but the SHA-256 hash doesn't match, so 401 Unauthorized.
                .andExpect(status().isUnauthorized());
    }

    // ---------- helpers ----------

    // Creates a tenant row straight in the database and returns its id.
    private UUID newTenant() {
        // A random id, so every test has its own tenant and tests don't affect each
        // other.
        UUID id = UUID.randomUUID();
        // Plain SQL insert; each ? is filled with the values after it, in order.
        jdbc.update("INSERT INTO tenants (id, email, business_name) VALUES (?, ?, ?)",
                // The email is built from the id, so it is unique and lowercase, as the table
                // requires.
                id, id + "@example.com", "Test business");
        // Give the id back to the caller.
        return id;
    }

    // Pretends an OWNER of this tenant is logged in through Keycloak.
    // Only used to set things up (make keys and customers), never as the thing
    // being tested.
    private static RequestPostProcessor owner(UUID tenant) {
        // jwt() builds a fake JWT login without contacting Keycloak...
        return jwt()
                // ...puts the tenant_id claim in it, which CurrentTenant reads...
                .jwt(token -> token.claim("tenant_id", tenant.toString()))
                // ...and gives it the OWNER role.
                .authorities(new SimpleGrantedAuthority("ROLE_OWNER"));
    }

    // Asks the app for a new API key as the tenant's owner, and returns the key
    // text.
    private String newKey(UUID tenant) throws Exception {
        // POST /apikey as the owner...
        String body = mvc.perform(post("/apikey").with(owner(tenant)))
                // ...expect 201 Created...
                .andExpect(status().isCreated())
                // ...then take the response body as a String.
                .andReturn().getResponse().getContentAsString();
        // Read the key out of the JSON, which looks like { "data": { "apiKey": "..." }
        // }.
        return JsonPath.read(body, "$.data.apiKey");
    }

    // Creates a customer as the tenant's owner, and returns the new customer's id.
    private String newCustomer(UUID tenant) throws Exception {
        // POST /customer as the owner, with the customer JSON...
        String body = mvc.perform(post("/customer").with(owner(tenant))
                .contentType(MediaType.APPLICATION_JSON)
                .content(CUSTOMER))
                // ...expect 201 Created...
                .andExpect(status().isCreated())
                // ...then take the response body as a String.
                .andReturn().getResponse().getContentAsString();
        // Read the id out of the JSON, which looks like { "data": { "id": "..." } }.
        return JsonPath.read(body, "$.data.id");
    }

    // Logs a request in with an API key by adding the header "Authorization: Bearer
    // <key>".
    // Unlike owner(), this goes through your real ApikeySecurityFilter,
    // find_api_key and RLS.
    private static RequestPostProcessor key(String apiKey) {
        // A RequestPostProcessor is a small function: it gets the request, changes it,
        // returns it.
        return request -> {
            // Add the header exactly like a real client would.
            request.addHeader("Authorization", "Bearer " + apiKey);
            // Hand the changed request back.
            return request;
        };
    }
}
