package com.ventry.Ventry.domain.invoice;

import java.io.Serializable;

public record InvoiceId(Long value) implements Serializable {
    public InvoiceId {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("Invoice ID must be a positive number");
        }
    }
}
