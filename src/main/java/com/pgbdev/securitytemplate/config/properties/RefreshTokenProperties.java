package com.pgbdev.securitytemplate.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "api.refresh-token")
public record RefreshTokenProperties(
        String cookieName,
        int expiration
) {}
