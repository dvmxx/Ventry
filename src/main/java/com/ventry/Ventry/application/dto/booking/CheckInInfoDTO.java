package com.ventry.Ventry.application.dto.booking;

public record CheckInInfoDTO(
        int bookings,
        int closedBookings,
        int openBookings,
        int participants,
        int checkedParticipants,
        int uncheckedParticipants,
        int presentParticipants
) {}
