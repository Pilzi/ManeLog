package com.lytanic.service.bean;

import org.jspecify.annotations.Nullable;

public record AuthResponseBean(@Nullable String refreshToken,
                               @Nullable String accessToken,
                               @Nullable UserResponseBean user) {
}
