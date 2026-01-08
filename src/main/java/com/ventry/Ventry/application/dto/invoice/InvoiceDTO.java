package com.ventry.Ventry.application.dto.invoice;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record InvoiceDTO(
        Long id,
        Long bookingId,
        String eventName,
        LocalDateTime bookingDate,
        BigDecimal bookingPrice,
        BigDecimal participantsPrice,
        BigDecimal packagesPrice,
        BigDecimal totalPrice) {
}
