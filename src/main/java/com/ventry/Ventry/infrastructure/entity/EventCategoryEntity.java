package com.ventry.Ventry.infrastructure.entity;

public enum EventCategoryEntity {
    HIKING("Hiking"),
    SWIMMING("Swimming"),
    CYCLING("Cycling"),
    CAMPING("Camping"),
    SKIING("Skiing"),
    CLIMBING("Climbing");

    private final String displayName;

    EventCategoryEntity(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
