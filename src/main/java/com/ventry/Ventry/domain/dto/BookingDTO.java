package com.ventry.Ventry.domain.dto;

import java.math.BigDecimal;

public record BookingDTO(String bookingNumber, String eventNumber, String customerNumber, Long bookingDate,
                         String paymentMethod, int numberOfParticipants, int numberOfPackages,
                         BigDecimal participantsPrice, BigDecimal packagesPrice) {
}
