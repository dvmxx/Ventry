package com.ventry.Ventry.application.dto.event;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public record EventDTO(
        Long id,
        String eventNumber,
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
        int availablePlaces,
        String duration,
        String requirement,
        String equipment,
        String additionalPackage,
        BigDecimal additionalPackagePrice,
        List<String> images
) {};
