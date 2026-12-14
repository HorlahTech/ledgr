package com.awolumate.ledgr.application;

import java.util.Optional;
import java.util.UUID;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

import com.awolumate.ledgr.application.exception.InvalidAccessException;
import com.awolumate.ledgr.application.security.ApikeyAuthentication;

public final class CurrentTenant {

    private static final String CLAIM = "tenant_id";

    public static Optional<UUID> find() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth instanceof JwtAuthenticationToken token) {
            String value = token.getToken().getClaimAsString(CLAIM);
            if (value != null && !value.isBlank()) {
                return Optional.of(UUID.fromString(value));
            }
        } else if (auth instanceof ApikeyAuthentication apikey) {
            return Optional.of(apikey.getTenantId());
        }
        return Optional.empty();
    }

    public static UUID require() {
        return find().orElseThrow(() -> new InvalidAccessException("Invalid Tenant Id"));
    }
}
