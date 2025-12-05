package com.ventry.Ventry.domain.booking;

public record BookingId(Long value) {
    public BookingId {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("Booking ID must be a positive number");
        }
    }
}
