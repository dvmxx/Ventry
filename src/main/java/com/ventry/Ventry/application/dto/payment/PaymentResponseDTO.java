package com.ventry.Ventry.application.dto.payment;

import com.ventry.Ventry.domain.payment.PaymentStatus;
import java.time.LocalDateTime;

public record PaymentResponseDTO(
        Long paymentId,
        Long bookingId,
        String transactionId,
        PaymentStatus status,
        String message,
        LocalDateTime processedAt
) {}
