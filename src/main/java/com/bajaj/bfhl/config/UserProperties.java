package com.bajaj.bfhl.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.user")
public record UserProperties(
        String fullName,
        String dob,
        String email,
        String rollNumber
) {
}
