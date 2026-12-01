package com.lytanic.database.domain;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import org.jspecify.annotations.NonNull;

@Entity
@Table(name = "manelog_user")
public class ManelogUserEntity {
    @Nullable
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NonNull
    @Column(name = "email", nullable = false)
    private String email;

    @NonNull
    @Column(name = "secret", nullable = false)
    private String secret;

    protected ManelogUserEntity() {}

    public ManelogUserEntity(@NonNull String email,
                             @NonNull String secret) {
        this.email = email;
        this.secret = secret;
    }

    public @NonNull String getEmail() {
        return email;
    }

    public void setEmail(@NonNull String email) {
        this.email = email;
    }

    public @NonNull String getSecret() {
        return secret;
    }

    public void setSecret(@NonNull String secret) {
        this.secret = secret;
    }
}
