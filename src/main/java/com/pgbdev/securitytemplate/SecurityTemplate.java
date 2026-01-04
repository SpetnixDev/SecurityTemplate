package com.pgbdev.securitytemplate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class SecurityTemplate {
    public static void main(String[] args) {
        SpringApplication.run(SecurityTemplate.class, args);
    }
}
