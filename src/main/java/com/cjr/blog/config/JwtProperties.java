package com.cjr.blog.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "blog.jwt")
public record JwtProperties(
        String secret,
        long expirationMinutes,
        String issuer
) {
}
