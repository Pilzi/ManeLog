package com.lytanic.database.enums;

import jakarta.annotation.Nonnull;

public enum ManeLogRole {
    OWNER("OWNER"),
    ADMIN("ADMIN"),
    MEMBER("MEMBER");

    ManeLogRole(@Nonnull String role) {
    }
}
