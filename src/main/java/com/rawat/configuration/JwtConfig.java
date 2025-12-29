package com.rawat.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtConfig {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.header}")
    private String header;

    public String getSecret() {
        return secret;
    }

    public String getHeader() {
        return header;
    }
}
