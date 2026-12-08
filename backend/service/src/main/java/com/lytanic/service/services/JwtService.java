package com.lytanic.service.services;

import io.jsonwebtoken.Claims;
import jakarta.annotation.Nonnull;
import org.jspecify.annotations.NonNull;

import java.util.function.Function;

public interface JwtService {
    @NonNull
    String generateRefreshToken(@NonNull String email);

    @NonNull
    String generateAccessToken(@NonNull String email);

    @NonNull
    String extractEmail(@NonNull String token);

    boolean containAudience(@NonNull String token,
                            @NonNull String audience);

    <T> T extractClaim(@NonNull String token,@NonNull Function<Claims, T> claimsResolver);

    @NonNull
    Boolean validateToken(@Nonnull String token, @Nonnull String email);

    @NonNull
    Boolean validateToken(@Nonnull String token);

    boolean isRefreshToken(@NonNull String token);

    boolean isAccessToken(@NonNull String token);
}
