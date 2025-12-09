package com.ventry.Ventry.application.exception;

public class DuplicateEmailException extends RuntimeException {

    public DuplicateEmailException(String email) {
        super("The email address: " + email + " is already in use.");
    }

    public DuplicateEmailException(String message) {
        super(message);
    }
}
