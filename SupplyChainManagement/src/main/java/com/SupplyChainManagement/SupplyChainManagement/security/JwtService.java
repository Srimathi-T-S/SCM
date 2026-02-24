package com.SupplyChainManagement.SupplyChainManagement.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;
import java.util.UUID;

@Service
public class JwtService {

    private final SecretKey key;
    private final long accessExpMs;
    private final long refreshExpMs;

    public JwtService(
            @Value("${app.jwt.secret}") String secret,
            @Value("${app.jwt.accessTokenExpirationMs}") long accessExpMs,
            @Value("${app.jwt.refreshTokenExpirationMs}") long refreshExpMs
    ) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
        this.accessExpMs = accessExpMs;
        this.refreshExpMs = refreshExpMs;
    }

    public String generateAccessToken(UUID userId, String role) {
        return buildToken(userId.toString(), role, accessExpMs);
    }

    public String generateRefreshToken(UUID userId) {
        return buildToken(userId.toString(), null, refreshExpMs);
    }

    public Instant refreshTokenExpiryInstant() {
        return Instant.now().plusMillis(refreshExpMs);
    }

    private String buildToken(String subject, String role, long expMs) {
        Date now = new Date();
        Date exp = new Date(now.getTime() + expMs);

        var builder = Jwts.builder()
                .subject(subject)
                .issuedAt(now)
                .expiration(exp)
                .signWith(key);

        if (role != null) {
            builder.claim("role", role);
        }

        return builder.compact();// converts builder → actual JWT string
    }

    public UUID extractUserId(String token) {
        return UUID.fromString(
                Jwts.parser().verifyWith(key).build()
                        .parseSignedClaims(token)
                        .getPayload()
                        .getSubject()
        );
    }

    public String extractRole(String token) {
        return Jwts.parser().verifyWith(key).build()
                .parseSignedClaims(token)
                .getPayload()
                .get("role", String.class);
    }

    public boolean isValid(String token) {
        try {
            extractUserId(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
