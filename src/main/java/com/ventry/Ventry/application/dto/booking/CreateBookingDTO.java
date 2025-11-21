package com.ventry.Ventry.application.dto.booking;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public record CreateBookingDTO(
        @NotNull(message = "Event ID is required")
        Long eventId,

        @NotNull(message = "Customer information is required")
        @Valid //validate nested dto
        CreateCustomerDTO customer,

        @NotBlank(message = "Payment method is required")
        @Size(max = 50, message = "Payment method must be less than 50 characters")
        String paymentMethod,

        @Positive(message = "Number of participants must be at least 1")
        int numberOfParticipants,

        @PositiveOrZero(message = "Number of packages must be zero or more")
        int numberOfPackages
) {}
