package com.ventry.Ventry.application.dto.booking;

import java.math.BigDecimal;

public record PackageSummaryDTO(
        String name,
        Long quantity,
        BigDecimal unitPrice,
        BigDecimal total) {
}
