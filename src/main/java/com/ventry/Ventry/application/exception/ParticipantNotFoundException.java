package com.ventry.Ventry.application.exception;

public class ParticipantNotFoundException extends RuntimeException {

    public ParticipantNotFoundException(Long participantId) {
        super("Could not find participant with ID: " + participantId);
    }

    public ParticipantNotFoundException(String message) {
        super(message);
    }
}
