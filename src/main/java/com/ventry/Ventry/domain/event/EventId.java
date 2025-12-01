package com.ventry.Ventry.domain.event;

public record EventId(Long value) {
    public EventId {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("Event ID must be a positive number");
        }
    }
}
