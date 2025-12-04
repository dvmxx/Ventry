package com.ventry.Ventry.application.dto.payment;

import java.time.LocalDateTime;

public record PaymentResponseDTO(
        String transactionId,
        PaymentStatus status,
        String message,
        LocalDateTime processedAt
) {
    public enum PaymentStatus {
        SUCCESS,
        FAILED,
        PENDING,
        DECLINED
    }
}
