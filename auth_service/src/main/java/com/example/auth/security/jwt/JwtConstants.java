package com.example.auth.security.jwt;

public class JwtConstants {

    private JwtConstants() {
    }

    public static final String SECRET_KEY =
            "mySecretKeyForJwtGenerationMySecretKeyForJwtGeneration";

    public static final long JWT_EXPIRATION =
            86400000; // 24 Hours
}