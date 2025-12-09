package com.ventry.Ventry.application.exception;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(Long userId) {
        super("Could not find user with ID: " + userId);
    }

    public UserNotFoundException(String message) {
        super(message);
    }
}
