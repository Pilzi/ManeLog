package com.lytanic.database.bean;

import com.lytanic.database.enums.ManeLogRole;
import jakarta.annotation.Nonnull;
import org.jspecify.annotations.NonNull;

public record ManeLogUserBean(@Nonnull String email,
                              @Nonnull ManeLogRole role,
                              @NonNull Boolean forceSecretChange) {
}
