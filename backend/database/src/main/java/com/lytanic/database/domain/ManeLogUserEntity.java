package com.lytanic.database.domain;

import com.lytanic.database.enums.ManeLogRole;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcType;
import org.hibernate.dialect.type.PostgreSQLEnumJdbcType;
import org.jspecify.annotations.NonNull;

@Entity
@Table(name = "manelog_user")
public class ManeLogUserEntity {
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

    @Nonnull
    @JdbcType(value = PostgreSQLEnumJdbcType.class)
    @Column(name = "manelog_role", nullable = false)
    private ManeLogRole role;

    @Nonnull
    @Column(name = "force_secret_change", nullable = false)
    private Boolean forceSecretChange;

    protected ManeLogUserEntity() {}

    public ManeLogUserEntity(@NonNull String email,
                             @NonNull String secret,
                             @Nonnull ManeLogRole role,
                             @Nonnull Boolean forceSecretChange) {
        this.email = email;
        this.secret = secret;
        this.role = role;
        this.forceSecretChange = forceSecretChange;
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

    @Nonnull
    public ManeLogRole getRole() {
        return role;
    }

    public void setRole(@Nonnull ManeLogRole role) {
        this.role = role;
    }

    @Nonnull
    public Boolean getForceSecretChange() {
        return forceSecretChange;
    }

    public void setForceSecretChange(@Nonnull Boolean forceSecretChange) {
        this.forceSecretChange = forceSecretChange;
    }
}
