package com.ventry.Ventry.domain.payment;

import java.io.Serializable;

public record PaymentId(Long value) implements Serializable {
    public PaymentId {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("Payment ID must be a positive number");
        }
    }
}
