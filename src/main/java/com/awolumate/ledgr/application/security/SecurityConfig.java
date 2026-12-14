package com.awolumate.ledgr.application.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.oauth2.server.resource.web.BearerTokenResolver;
import org.springframework.security.oauth2.server.resource.web.DefaultBearerTokenResolver;
import org.springframework.security.oauth2.server.resource.web.authentication.BearerTokenAuthenticationFilter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity

public class SecurityConfig {

    private final AuthenticationProblems authenticationProblems;
    private final ApikeySecurityFilter apikeySecurityFilter;

    SecurityConfig(ApikeySecurityFilter apikeySecurityFilter, AuthenticationProblems authenticationProblems) {
        this.apikeySecurityFilter = apikeySecurityFilter;
        this.authenticationProblems = authenticationProblems;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/actuator/health").permitAll()
                .requestMatchers("/customer").hasAnyRole("OWNER", "ACCOUNTANT")
                .requestMatchers("/apikey/**").hasRole("OWNER")
                .anyRequest().authenticated())
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(authenticationProblems))
                .csrf(csrf -> csrf.ignoringRequestMatchers(request -> request.getHeader("Authorization") != null))
                .addFilterBefore(
                        apikeySecurityFilter,
                        BearerTokenAuthenticationFilter.class)
                .oauth2ResourceServer(oauth2 -> oauth2.bearerTokenResolver(jwtOnlyResolver())
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(keycloakJwtConverter())));

        return http.build();
    }

    @Bean
    public JwtAuthenticationConverter keycloakJwtConverter() {
        JwtGrantedAuthoritiesConverter converter = new JwtGrantedAuthoritiesConverter();

        converter.setAuthoritiesClaimName("roles");
        converter.setAuthorityPrefix("ROLE_");

        RoleConverter roleConverter = new RoleConverter();

        JwtAuthenticationConverter jwtConverter = new JwtAuthenticationConverter();
        jwtConverter.setJwtGrantedAuthoritiesConverter(roleConverter);
        return jwtConverter;
    }

    private BearerTokenResolver jwtOnlyResolver() {
        DefaultBearerTokenResolver defaultResolver = new DefaultBearerTokenResolver();
        return request -> {
            String token = defaultResolver.resolve(request);
            return (token != null && apikeySecurityFilter.isJwt(token)) ? token : null;
        };
    }
}

// }
