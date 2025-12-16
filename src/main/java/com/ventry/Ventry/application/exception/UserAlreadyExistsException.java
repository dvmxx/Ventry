package com.ventry.Ventry.application.exception;

public class UserAlreadyExistsException extends RuntimeException {

    public UserAlreadyExistsException(String username) {
        super("Username '" + username + "' is already taken.");
    }
}