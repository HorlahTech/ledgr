package com.awolumate.ledgr.application.exception;

import org.springframework.http.HttpStatus;

public class InvalidAccessException extends AppException {

    public  InvalidAccessException(String message) {
        super(message, HttpStatus.FORBIDDEN, "INVALID_ACCESS");

    }
    
}
