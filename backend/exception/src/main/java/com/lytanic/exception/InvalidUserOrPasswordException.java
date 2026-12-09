package com.lytanic.exception;

public class InvalidUserOrPasswordException extends RuntimeException {
    public InvalidUserOrPasswordException() {
        super("Invalid email or password");
    }
}
