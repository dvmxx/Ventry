package com.ventry.Ventry.application.dto.event;

import jakarta.validation.constraints.*;

public record CreateEventCategoryDTO(
    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must be less than 100 characters")
    String name,

    @Size(max = 300, message = "Description must be less than 300 characters")
    String description
) {}
