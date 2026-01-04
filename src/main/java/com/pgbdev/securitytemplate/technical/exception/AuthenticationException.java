package com.pgbdev.securitytemplate.technical.exception;

import com.pgbdev.securitytemplate.domain.auth.User;
import com.pgbdev.securitytemplate.technical.config.ErrorCode;

public class AuthenticationException extends APIException {
    public AuthenticationException(String message) {
        super(message, User.class, message);
    }

    @Override
    public ErrorCode getErrorCode() {
        return ErrorCode.AUTHENTICATION_FAILED;
    }
}
