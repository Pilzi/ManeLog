package com.lytanic.service.bean;

import org.jspecify.annotations.NonNull;

public record LoginRequestBean(@NonNull String email,
                               @NonNull String password) {
}
