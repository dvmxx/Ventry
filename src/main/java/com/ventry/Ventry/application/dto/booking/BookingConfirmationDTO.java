package com.ventry.Ventry.application.dto.booking;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public record BookingConfirmationDTO(
        Long bookingId,
        String bookingNumber,
        LocalDateTime bookingDate,
        CustomerDTO customer,
        String paymentMethod,
        int numberOfParticipants,
        int numberOfPackages,
        BigDecimal participantsPrice,
        BigDecimal packagesPrice,
        BigDecimal totalPrice,
        EventSummaryDTO event
) {
    public record EventSummaryDTO(
            Long id,
            String eventNumber,
            String name,
            String organizer,
            String description,
            String location,
            LocalDate startDate,
            LocalDate endDate,
            LocalTime startTime,
            LocalTime endTime,
            String duration,
            String category,
            String requirement,
            String equipment,
            String additionalPackage
    ) {}
}
