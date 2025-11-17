package com.ventry.Ventry.application.dto.booking;

public record CreateBookingDTO(
        Long eventId,
        CreateCustomerDTO customer,
        String paymentMethod,
        int numberOfParticipants,
        int numberOfPackages
) {}
