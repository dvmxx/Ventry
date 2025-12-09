package com.ventry.Ventry.application.exception;

public class EventCapacityExceededException extends RuntimeException {

    public EventCapacityExceededException(Long eventId) {
        super("The capacity for event with ID: " + eventId + " has been exceeded.");
    }

    public EventCapacityExceededException(String message) {
        super(message);
    }
}
