package com.lytanic.security.helper;
import jakarta.annotation.Nonnull;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.RequestScope;

import java.util.Collection;

@Service
@RequestScope
public class UserSession implements UserDetails {
    @Nonnull
    private final String email;

    @Nonnull
    private final Collection<? extends GrantedAuthority> authorities;

    public UserSession(@NonNull String email, @NonNull Collection<? extends GrantedAuthority> authorities) {
        this.email = email;
        this.authorities = authorities;
    }

    @Nonnull
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public @Nullable String getPassword() {
        return null;
    }

    @Override
    @Nonnull
    public String getUsername() {
        return this.email;
    }
}

