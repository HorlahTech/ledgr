package com.awolumate.ledgr;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.DynamicPropertyRegistrar;
import org.testcontainers.postgresql.PostgreSQLContainer;

@TestConfiguration(proxyBeanMethods = false)
public class PostgressContainer {

    private static final String APP_PASSWORD = "test-only";

    @Bean
    PostgreSQLContainer postgressContainer() {
        return new PostgreSQLContainer("postgres:16")
                .withDatabaseName("ledgr")
                .withUsername("ledgr")
                .withPassword("user");
    }

    @Bean
    DynamicPropertyRegistrar databaseProperties(PostgreSQLContainer postgres) {
        return registry -> {

            registry.add("spring.flyway.url", postgres::getJdbcUrl);
            registry.add("spring.flyway.user", postgres::getUsername);
            registry.add("spring.flyway.password", postgres::getPassword);
            registry.add("spring.flyway.placeholders.appdbpassword", () -> APP_PASSWORD);

            // The app runs as ledgr_app, so RLS applies, like prod.
            registry.add("spring.datasource.url", postgres::getJdbcUrl);
            registry.add("spring.datasource.username", () -> "ledgr_app");
            registry.add("spring.datasource.password", () -> APP_PASSWORD);
        };
    }
}