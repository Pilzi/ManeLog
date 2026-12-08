package com.lytanic.service.services.impl;

import com.lytanic.service.services.JwtService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.Nonnull;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

@Service
public class JwtServiceImpl implements JwtService {
    public static final long THIRTY_DAYS_MS = 1000L * 60L * 60L * 24L * 30L;
    public static final long THIRTY_MINUTES_IN_MS = 1000L * 60L * 30;
    public static final String FULL_API_ACCESS_AUDIENCE = "api.manelog.com";

    public static final String TOKEN_TYPE_CLAIM = "token_type";
    public static final String TOKEN_TYPE_ACCESS = "access";
    public static final String TOKEN_TYPE_REFRESH = "refresh";

    @Value("${jwt.secret.key}")
    public String SECRET;

    @Override
    @NonNull
    public String generateRefreshToken(@NonNull String email) {
        Map<String, Object> claims = new HashMap<>();
        claims.put(TOKEN_TYPE_CLAIM, TOKEN_TYPE_REFRESH);

        return createToken(claims, email, THIRTY_DAYS_MS, FULL_API_ACCESS_AUDIENCE);
    }

    @Override
    public @NonNull String generateAccessToken(@NonNull String email) {
        Map<String, Object> claims = new HashMap<>();
        claims.put(TOKEN_TYPE_CLAIM, TOKEN_TYPE_ACCESS);

        return createToken(claims, email, THIRTY_MINUTES_IN_MS, FULL_API_ACCESS_AUDIENCE);
    }

    private String createToken(@NonNull Map<String, Object> claims,
                               @NonNull String username,
                               long expiration,
                               @NonNull String audience) {
        JwtBuilder jwtBuilder = Jwts.builder()
                .claims(claims)
                .subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSignKey());

        jwtBuilder.audience().add(audience);

        return jwtBuilder
                .compact();
    }

    private SecretKey getSignKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    @Nonnull
    public String extractEmail(@NonNull String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public java.util.Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public <T> T extractClaim(@NonNull String token, @NonNull Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public boolean containAudience(@NonNull String token,
                                   @NonNull String audience) {
        return extractAudience(token).contains(audience);
    }

    private <T> T getTokenClaims(@NonNull String token, @NonNull Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    @Nonnull
    private Claims extractAllClaims(@NonNull String token) {
        return Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    @Nonnull
    private Set<String> extractAudience(@NonNull String token) {
        return Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getAudience();
    }

    @Nonnull
    private Boolean isTokenExpired(@Nonnull String token) {
        return extractExpiration(token).before(new Date());
    }

    public @NonNull Boolean validateToken(@Nonnull String token, @Nonnull String email) {
        final String extractedEmail = extractEmail(token);
        return (extractedEmail.equals(email) && !isTokenExpired(token));
    }

    public @NonNull Boolean validateToken(@Nonnull String token) {
        return !isTokenExpired(token);
    }

    @Override
    public boolean isRefreshToken(@NonNull String token) {
        return hasType(token, TOKEN_TYPE_REFRESH, FULL_API_ACCESS_AUDIENCE);
    }

    @Override
    public boolean isAccessToken(@NonNull String token) {
        return hasType(token, TOKEN_TYPE_ACCESS, FULL_API_ACCESS_AUDIENCE);
    }

    private boolean hasType(@NonNull String token,
                            @NonNull String type,
                            @NonNull String audience) {
        try {
            Claims claims = extractAllClaims(token);
            return type.equals(claims.get(TOKEN_TYPE_CLAIM, String.class)) && claims.getAudience().contains(audience);
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}
