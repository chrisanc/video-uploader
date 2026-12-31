package com.example.demo.service;

import java.util.Calendar;
import java.util.Date;
import java.util.UUID;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
    private SecretKey key;
    public JwtService(@Value("${jwt.secret-key}") String secret) {
        this.key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
    }

    public String issueToken(UUID id, int msToExpire) {
        return Jwts
            .builder()
            .subject(id.toString())
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + msToExpire))
            .signWith(this.key)
            .compact();
    }

    public boolean hasExpired(String token) {
        Claims claims = Jwts
            .parser()
            .verifyWith(this.key)
            .build()
            .parseSignedClaims(token)
            .getPayload();

        return claims.getExpiration().before(new Date());
    }
}
