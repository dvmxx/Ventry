package com.ventry.Ventry.application.exception;

public class HikingRouteNotFoundException extends RuntimeException {
    public HikingRouteNotFoundException(String message) {
        super(message);
    }
}
