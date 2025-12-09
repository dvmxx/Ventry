package com.ventry.Ventry.domain.event;

public record AdditionalPackageId(Long value) {
    public AdditionalPackageId {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("AdditionalPackage ID must be a positive number");
        }
    }
}
