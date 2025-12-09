package com.ventry.Ventry.application.exception;

public class BookingNotFoundException extends RuntimeException {

    public BookingNotFoundException(Long bookingId) {
        super("Could not find booking with ID: " + bookingId);
    }

    public BookingNotFoundException(String message) {
        super(message);
    }
}
