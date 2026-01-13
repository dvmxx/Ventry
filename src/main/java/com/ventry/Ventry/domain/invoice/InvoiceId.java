package com.ventry.Ventry.domain.invoice;

public record InvoiceId(Long value) {
    public InvoiceId {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("Invoice ID must be a positive number");
        }
    }
}
