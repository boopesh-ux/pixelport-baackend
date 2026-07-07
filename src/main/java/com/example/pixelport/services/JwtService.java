package com.example.pixelport.services;

import org.springframework.stereotype.Service;

@Service
public class JwtService {

    public String generateToken(String username, String role) {
        return "mock-jwt-token-" + username + "-" + role;
    }

    public String extractUsername(String token) {
        String withoutPrefix = token.replace("mock-jwt-token-", "");
        int dashIndex = withoutPrefix.lastIndexOf("-");
        return dashIndex > 0 ? withoutPrefix.substring(0, dashIndex) : withoutPrefix;
    }

}
