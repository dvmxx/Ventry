package com.ventry.Ventry.application.dto.event;

import java.math.BigDecimal;

public record AdditionalPackageDTO(
    Long id,
    String name,
    String description,
    BigDecimal price
) {}
