package com.pgbdev.securitytemplate.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties({
        com.pgbdev.securitytemplate.config.properties.CorsProperties.class,
        com.pgbdev.securitytemplate.config.properties.RefreshTokenProperties.class
})
public class AppConfig {
}
