package com.ventry.Ventry.application.dto.booking;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CheckInBookingDTO(
        Long id,
        Long eventId,
        String firstName,
        String lastName,
        LocalDateTime bookingDate,
        int numberOfParticipants,
        int numberOfPackages
) {}
