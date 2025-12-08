package com.ventry.Ventry.presentation.ui.form;

import com.ventry.Ventry.application.validation.ValidDateRange;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@ToString
@NoArgsConstructor
@ValidDateRange
public class EventForm {

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must be less than 100 characters")
    private String name;

    private String location;
    private String description;
    private String organizer;

    @PositiveOrZero(message = "Minimum participants must be zero or more")
    private int minParticipants;

    @PositiveOrZero(message = "Maximum participants must be zero or more")
    private int maxParticipants;

    @FutureOrPresent(message = "Start date must be today or in the future")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    @DateTimeFormat(pattern = "HH:mm")
    private LocalTime startTime;

    @DateTimeFormat(pattern = "HH:mm")
    private LocalTime endTime;

    @PositiveOrZero(message = "Price must be zero or more")
    private BigDecimal price;

    @NotNull(message = "Category is required")
    private Long categoryId;

    private String requirement;
    private String equipment;

    private java.util.List<Long> additionalPackageIds;
}
