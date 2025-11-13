package com.ventry.Ventry.domain.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public record EventDTO(String eventNumber, //e.g. HIK-2025-3
                       String organizer,
                       String name,
                       String description,
                       int minParticipants,
                       int maxParticipants,
                       String location,
                       LocalDate startDate,
                       LocalDate endDate,
                       LocalTime startTime,
                       LocalTime endTime,
                       BigDecimal price,
                       String category,
                       String requirement,
                       String equipment,
                       String additionalPackage,
                       BigDecimal additionalPackagePrice) {
}


