package com.awolumate.ledgr.application.config;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
public class PropertiesLogger {

    private static final Logger log = LoggerFactory.getLogger(PropertiesLogger.class);
    private final Environment env;

    public PropertiesLogger(Environment env) {
        this.env = env;
    }

    @PostConstruct
    public void logProperties() {
        log.error("=== RESOLVED DATASOURCE PROPERTIES ===");
        log.error("Active Profiles: {}", String.join(", ", env.getActiveProfiles()));
        log.error("spring.datasource.url: {}", env.getProperty("spring.datasource.url"));
        log.error("spring.datasource.username: {}", env.getProperty("spring.datasource.username"));
        log.error("spring.datasource.driver-class-name: {}", env.getProperty("spring.datasource.driver-class-name"));
        log.error("spring.datasource.password is set: {}", env.getProperty("spring.datasource.password") != null);
        log.error("======================================");
    }
}
