package com.ventry.Ventry.domain.event;

public record EventCategoryId(Long value) {
    public EventCategoryId {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("EventCategory ID must be a positive number");
        }
    }
}
