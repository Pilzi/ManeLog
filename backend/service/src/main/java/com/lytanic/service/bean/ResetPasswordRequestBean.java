package com.lytanic.service.bean;

import org.jspecify.annotations.NonNull;

public record ResetPasswordRequestBean(@NonNull String secretBefore,
                                       @NonNull String secretAfter) {
}
