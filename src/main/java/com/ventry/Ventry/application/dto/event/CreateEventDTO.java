package com.ventry.Ventry.application.dto.event;

import com.ventry.Ventry.application.validation.ValidDateRange;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@ValidDateRange
public record CreateEventDTO(
        @NotBlank(message = "Name is required")
        @Size(max = 100, message = "Name must be less than 100 characters")
        String name,

        @Size(max = 300, message = "Description must be less than 300 characters")
        String description,

        @NotBlank(message = "Organizer is required")
        @Size(max = 100, message = "Organizer must be less than 100 characters")
        String organizer,

        @NotBlank(message = "Location is required")
        @Size(max = 200, message = "Location must be less than 200 characters")
        String location,

        @NotNull(message = "Start date is required")
        @FutureOrPresent(message = "Start date cannot be in the past")
        LocalDate startDate,

        @NotNull(message = "End date is required")
        LocalDate endDate,

        @NotNull(message = "Start time is required")
        LocalTime startTime,

        @NotNull(message = "End time is required")
        LocalTime endTime,

        @NotNull(message = "Price is required")
        @PositiveOrZero(message = "Price must be zero or more")
        BigDecimal price,

        @NotBlank(message = "Category is required")
        String category,

        @PositiveOrZero(message = "Minimum participants must be zero or more")
        int minParticipants,

        @Positive(message = "Maximum participants must be at least 1")
        int maxParticipants,

        @Size(max = 300, message = "Requirements must be less than 300 characters")
        String requirement,

        @Size(max = 500, message = "Equipment must be less than 500 characters")
        String equipment,

        @Size(max = 200, message = "Additional package must be less than 200 characters")
        String additionalPackage
) {}
