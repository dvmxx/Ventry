package com.ventry.Ventry.application.dto.invoice;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record InvoiceDTO(
        Long id,
        Long bookingId,
        Long customerId,

        String eventName,
        LocalDate eventStartDate,
        String eventLocation,
        LocalDateTime issuedAt,

        BigDecimal baseBookingAmount,
        BigDecimal additionalPackagesAmount,
        BigDecimal totalAmount) {
}
