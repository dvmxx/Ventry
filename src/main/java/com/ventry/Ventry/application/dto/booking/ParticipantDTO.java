package com.ventry.Ventry.application.dto.booking;

public record ParticipantDTO(
        String firstName,
        String lastName,
        boolean present,
        boolean equipmentHandedOut,
        boolean additionalPackageHandedOut
) {}
