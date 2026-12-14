package com.awolumate.ledgr.application.exception;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.AuthenticationException;

public class AuthException extends AuthenticationException {

    public AuthException(@Nullable String msg) {
        super(msg);
        // TODO Auto-generated constructor stub
    }

}
