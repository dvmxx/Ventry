package com.ventry.Ventry.application.dto.event;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public record EventSummaryDTO(
        Long id,
        String name,
        String organizer,
        String description,
        String category,
        String location,
        LocalDate startDate,
        LocalDate endDate,
        LocalTime startTime,
        LocalTime endTime,
        String duration,
        int maxParticipants,
        int availableCapacity,
        BigDecimal price,
        String requirement,
        String equipment,
        String additionalPackage,
        BigDecimal additionalPackagePrice
) {}
