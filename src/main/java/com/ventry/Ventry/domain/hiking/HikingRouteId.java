package com.ventry.Ventry.domain.hiking;

import java.util.UUID;

public record HikingRouteId(String value) {
    public HikingRouteId {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("HikingRouteId cannot be null or empty");
        }
    }

    public static HikingRouteId generate() {
        return new HikingRouteId(UUID.randomUUID().toString()); //generate random uuid for no conflicts with event id
    }

    public static HikingRouteId of(String value) {
        return new HikingRouteId(value); //create from existing value
    }
}

