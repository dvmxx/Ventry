package com.ventry.Ventry.application.dto.booking;

import java.math.BigDecimal;

public record BookedPackageDTO(
    Long packageId,
    BigDecimal price
) {}
