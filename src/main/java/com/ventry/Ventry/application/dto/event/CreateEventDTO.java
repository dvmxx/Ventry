package com.ventry.Ventry.application.dto.event;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public record CreateEventDTO(
        String name,
        String description,
        String organizer,
        String location,
        LocalDate startDate,
        LocalDate endDate,
        LocalTime startTime,
        LocalTime endTime,
        BigDecimal price,
        String category,
        int minParticipants,
        int maxParticipants,
        String requirement,
        String equipment,
        String additionalPackage
) {};
