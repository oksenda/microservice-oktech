package com.oktech.gateway_service.utilities;


import com.oktech.base_module.utilities.BaseApplicationConstant;
import com.oktech.gateway_service.models.TokenClaimGateway;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.UUID;
import java.util.function.Function;

@Component
public class JwtUtil {

    @Value("${security.jwt.secret}")
    private String secret;

    @Value("${security.jwt.expiration-ms}")
    private long expirationMs;

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String generateToken(String subject, TokenClaimGateway tokenClaim) {
        return Jwts.builder()
                .id(UUID.randomUUID().toString())
                .subject(subject)
                .claim("userId", tokenClaim.getUserId())
                .claim("role", tokenClaim.getRole())
                .claim("fullName",tokenClaim.getFullName())
                .claim("email",tokenClaim.getEmail())
                .claim("phoneNumber",tokenClaim.getPhoneNumber())
                .claim("gatewayKey", BaseApplicationConstant.gatewaySecret)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expirationMs))
                .signWith(getSigningKey())
                .compact();
    }
    public TokenClaimGateway extractTokenClaim(String token) {
        Claims claims = extractAllClaims(token);

        return TokenClaimGateway.builder()
                .userId(claims.get("userId", Long.class))
                .role(claims.get("role", String.class))
                .fullName(claims.get("fullName", String.class))
                .email(claims.get("email", String.class))
                .phoneNumber(claims.get("phoneNumber", String.class))
                .build();
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public Long extractUserId(String token) {
        return extractAllClaims(token).get("userId", Long.class);
    }

    public String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }

    public boolean isTokenValid(String token) {
        try {
            return !isTokenExpired(token);
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }

    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
