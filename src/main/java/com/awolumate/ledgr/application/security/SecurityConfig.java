package com.awolumate.ledgr.application.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration 
@EnableWebSecurity 
@EnableMethodSecurity 

public class SecurityConfig {
    
@Bean 
    public  SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
            http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/actuator/health").permitAll()
                .requestMatchers("/customer").hasRole("OWNER")
                .anyRequest().authenticated()
            )
            .oauth2ResourceServer(oauth2 ->oauth2.jwt((jwt) -> jwt.jwtAuthenticationConverter(null)));
      return      http.build();
    }


       @Bean
    public JwtAuthenticationConverter keycloakJwtConverter() {
        JwtGrantedAuthoritiesConverter converter = new JwtGrantedAuthoritiesConverter();
        // Do NOT set default authority prefix here — we handle it in custom converter
        converter.setAuthoritiesClaimName("roles");
         converter.setAuthorityPrefix("ROLE_");

RoleConverter roleConverter = new RoleConverter();

        JwtAuthenticationConverter jwtConverter = new JwtAuthenticationConverter();
        jwtConverter.setJwtGrantedAuthoritiesConverter(roleConverter);
        return jwtConverter;
    }
}

// }
