package com.pgbdev.securitytemplate.technical.exception;

import com.pgbdev.securitytemplate.technical.config.ErrorCode;

public class InvalidDataException extends APIException {
    public InvalidDataException(String message) {
        super(message, Object.class, message);
    }

    @Override
    public ErrorCode getErrorCode() {
        return null;
    }
}
