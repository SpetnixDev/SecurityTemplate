package com.pgbdev.securitytemplate.technical.exception;

import com.pgbdev.securitytemplate.technical.config.ErrorCode;
import lombok.Getter;

@Getter
public abstract class APIException extends RuntimeException {
    private final String entity;
    private final String customMessage;

    public APIException(String message, Class<?> clazz, String customMessage) {
        super(message);

        this.entity = clazz.getSimpleName();
        this.customMessage = customMessage;
    }

    public abstract ErrorCode getErrorCode();
}
