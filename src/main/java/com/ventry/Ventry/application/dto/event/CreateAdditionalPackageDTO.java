package com.ventry.Ventry.application.dto.event;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateAdditionalPackageDTO(
    @NotBlank(message = "Additional package name is required")
    String name,
    String description,
    @NotNull(message = "Additional package price is required")
    @DecimalMin(value = "0.00", message = "Additional package price must be positive")
    BigDecimal price
) {}
