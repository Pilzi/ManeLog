package com.lytanic.exception;

import org.jspecify.annotations.NonNull;

public class InvalidRegistrationException extends RuntimeException {
    public InvalidRegistrationException(@NonNull String message) {
        super(message);
    }
}
