package com.awolumate.ledgr.application.security;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;


import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

@Component
public class RoleConverter implements  Converter<Jwt, Collection<GrantedAuthority>>{

    @Override
    public Collection<GrantedAuthority> convert(Jwt source) {

     final  List<GrantedAuthority> authorities = new ArrayList<GrantedAuthority>();

 Map<String, Object> resourceAccess = source.getClaim("resource_access");
        if (resourceAccess != null) {
            resourceAccess.values().stream()
                .filter(v -> v instanceof Map)
                .flatMap(v -> {
                    Map<String, Object> clientRoles = (Map<String, Object>) v;
                    List<String> roles = (List<String>) clientRoles.getOrDefault("roles", List.of());
                    return roles.stream();
                })
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.toUpperCase()))
                .forEach(authorities::add);
                
        }

      return authorities;
    }

}
