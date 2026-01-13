package com.ventry.Ventry.application.dto.booking;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BookingDTO(
        Long id,
        Long eventId,
        CustomerDTO customer,
        LocalDateTime bookingDate,
        int numberOfParticipants,
        BigDecimal bookingPrice,
        BigDecimal participantsPrice,
        BigDecimal packagesPrice,
        BigDecimal totalPrice,
        boolean checkedIn,
        boolean checkedOut,
        String selectedPathDifficulty // for hiking
) {
}
