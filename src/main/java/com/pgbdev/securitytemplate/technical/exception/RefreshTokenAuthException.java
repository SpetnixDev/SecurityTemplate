package com.pgbdev.securitytemplate.technical.exception;

import com.pgbdev.securitytemplate.domain.auth.RefreshToken;
import com.pgbdev.securitytemplate.technical.config.ErrorCode;

public class RefreshTokenAuthException extends APIException {
    public RefreshTokenAuthException(String cause, String customMessage) {
        super("Authentication failed from refresh token verification: " + cause,
              RefreshToken.class,
              customMessage);
    }

  @Override
  public ErrorCode getErrorCode() {
    return ErrorCode.AUTHENTICATION_FAILED;
  }
}
