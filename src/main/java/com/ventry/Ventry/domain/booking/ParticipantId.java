package com.ventry.Ventry.domain.booking;

public record ParticipantId(Long value) {
    public ParticipantId {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("Participant ID must be a positive number");
        }
    }
}
