package com.lytanic.database.bean;

import com.lytanic.database.enums.ManeLogRole;
import jakarta.annotation.Nonnull;

public record ManeLogUserBean(@Nonnull String email,
                              @Nonnull ManeLogRole role) {
}
