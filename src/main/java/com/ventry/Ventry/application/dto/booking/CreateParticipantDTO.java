package com.ventry.Ventry.application.dto.booking;

public record CreateParticipantDTO(
        String firstName,
        String lastName,
        boolean equipment,
        boolean additionalPackage
) {}
