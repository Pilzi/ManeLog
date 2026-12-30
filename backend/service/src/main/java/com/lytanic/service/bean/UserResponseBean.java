package com.lytanic.service.bean;

import org.jspecify.annotations.NonNull;

public record UserResponseBean(@NonNull String email,
                               @NonNull Boolean forcePasswordChange) {
}
