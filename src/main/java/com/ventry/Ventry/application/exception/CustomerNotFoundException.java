package com.ventry.Ventry.application.exception;

public class CustomerNotFoundException extends RuntimeException {

    public CustomerNotFoundException(Long customerId) {
        super("Could not find customer with ID: " + customerId);
    }

    public CustomerNotFoundException(String message) {
        super(message);
    }
}
