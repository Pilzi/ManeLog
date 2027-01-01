package com.lytanic.service.bean;

import com.lytanic.database.enums.ManeLogRole;
import org.jspecify.annotations.NonNull;

public record UserResponseBean(@NonNull String email,
                               @NonNull Boolean forcePasswordChange,
                               @NonNull ManeLogRole role) {
}
