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
        Long categoryId,
        String categoryName,
        int minParticipants,
        int maxParticipants,
        int availablePlaces,
        String duration,
        String requirement,
        String equipment,
        List<Long> additionalPackageIds,
        List<String> images,
        String hikingRouteId //for hiking
) {};
