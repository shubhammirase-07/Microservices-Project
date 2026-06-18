package com.example.auth.security.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    private final SecretKey key =
            Keys.hmacShaKeyFor(
                    JwtConstants.SECRET_KEY.getBytes());

    public String generateToken(String mobileNo) {

        return Jwts.builder()
                .subject(mobileNo)
                .issuedAt(new Date())
                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + JwtConstants.JWT_EXPIRATION))
                .signWith(key)
                .compact();
    }
}