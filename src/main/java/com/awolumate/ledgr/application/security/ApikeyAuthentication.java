package com.awolumate.ledgr.application.security;
import java.util.Collection;
import java.util.UUID;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

public class ApikeyAuthentication extends AbstractAuthenticationToken {

    private final UUID tenantId;

    public ApikeyAuthentication(UUID tenantId, Collection<? extends GrantedAuthority> authorities) {
        super(authorities);
        this.tenantId = tenantId;
        setAuthenticated(true);
    }

    public UUID getTenantId() {
        return tenantId;
    }

    @Override
    public Object getPrincipal() {
        return tenantId;
    }

    @Override
    public Object getCredentials() {
        return null;
    }
}