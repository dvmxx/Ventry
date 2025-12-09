package com.ventry.Ventry.application.dto.booking;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.List;

public record CreateBookingDTO(
        @NotNull(message = "Event ID is required")
        Long eventId,

        @NotNull(message = "Customer information is required")
        @Valid
        CreateCustomerDTO customer,

        @NotBlank(message = "Payment method is required")
        @Size(max = 50, message = "Payment method must be less than 50 characters")
        String paymentMethod,

        @NotNull(message = "Participants are required")
        @Size(min = 1, message = "At least one participant is required")
        @Valid
        List<CreateParticipantDTO> participants
) {}
