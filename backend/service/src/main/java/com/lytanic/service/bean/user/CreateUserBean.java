package com.lytanic.service.bean.user;

import org.jspecify.annotations.NonNull;

public record CreateUserBean(
        @NonNull String email,
        @NonNull String password
) {
}
