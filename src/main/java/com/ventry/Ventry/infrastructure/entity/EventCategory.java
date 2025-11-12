package com.ventry.Ventry.infrastructure.entity;

public enum EventCategory {
    HIKING("Hiking"),
    SWIMMING("Swimming"),
    CYCLING("Cycling"),
    CAMPING("Camping"),
    SKIING("Skiing"),
    CLIMBING("Climbing");


    private final String displayName;

    EventCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
