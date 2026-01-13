package com.ventry.Ventry.application.exception;

public class EventNotFoundException extends RuntimeException {

    public EventNotFoundException(Long eventId) {
        super("Could not find event with ID: " + eventId);
    }

    public EventNotFoundException(String message) {
        super(message);
    }
}
