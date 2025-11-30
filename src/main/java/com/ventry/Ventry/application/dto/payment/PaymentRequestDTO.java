package com.ventry.Ventry.application.dto.payment;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record PaymentRequestDTO(
        @NotNull(message = "Booking ID is required.")
        Long bookingId,

        @NotBlank(message = "Payment method is required.")
        String paymentMethod,

        @NotNull(message = "Amount is required")
        @Positive(message = "Amount must be positive")
        BigDecimal amount,

        @NotBlank(message = "Customer email is required")
        String customerEmail,

        String customerName
) {}
