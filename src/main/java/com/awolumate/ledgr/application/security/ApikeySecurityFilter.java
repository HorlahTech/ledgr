package com.awolumate.ledgr.application.security;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.awolumate.ledgr.application.config.HashUtil;
import com.awolumate.ledgr.application.exception.AuthException;
import com.awolumate.ledgr.tennant.domain.ApiKeyRepositories;
import com.awolumate.ledgr.tennant.domain.ApikeyLookup;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class ApikeySecurityFilter extends OncePerRequestFilter {

    private final String HEADERKEY = "Authorization";
    private final String TOKENPREFIX = "Bearer";
    ApiKeyRepositories apikeyRepositories;

    AuthenticationProblems authenticationProblems;

    public ApikeySecurityFilter(ApiKeyRepositories apikeyRepositories,
            AuthenticationProblems authenticationProblems) {
        this.apikeyRepositories = apikeyRepositories;

        this.authenticationProblems = authenticationProblems;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        try {

            String authHeader = request.getHeader(HEADERKEY);
            if (authHeader == null || authHeader.isBlank() || authHeader.isEmpty() || isJwt(authHeader)) {
                filterChain.doFilter(request, response);
                return;
            }
            if (authHeader.length() < 13) {
                throw new AuthException("Invalid Authorization token");
            }
            String prefix = authHeader.substring(TOKENPREFIX.length() + 1, 13).trim();

            ApikeyLookup key = apikeyRepositories.lookupForLogin(prefix)
                    .orElseThrow(() -> new AuthException("Invalid Authorization token"));

            if (key.getRevokedAt() != null) {
                throw new AuthException("Authorization token revoked on" + key.getRevokedAt());
            }
            try {
                if (!HashUtil.isSha256Match(authHeader.substring(TOKENPREFIX.length() + 1).trim(), key.getHash())) {
                    throw new AuthException("Invalid Authorization token");
                }
            } catch (NoSuchAlgorithmException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

            ApikeyAuthentication authUser = new ApikeyAuthentication(key.getTenantId(),
                    List.of(new SimpleGrantedAuthority("ROLE_ACCOUNTANT")));

            authUser.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

            context.setAuthentication(authUser);
            SecurityContextHolder.setContext(context);
            filterChain.doFilter(request, response);
        } catch (AuthenticationException e) {
            // TODO: handle exception
            SecurityContextHolder.clearContext();
            authenticationProblems.commence(request, response, e);
            return;
        }

    }

    public boolean isJwt(String token) {
        if (token == null || token.isBlank()) {
            return false;
        }

        String[] parts = token.split("\\.");
        return parts.length == 3
                && !parts[0].isEmpty()
                && !parts[1].isEmpty()
                && !parts[2].isEmpty();
    }
}
