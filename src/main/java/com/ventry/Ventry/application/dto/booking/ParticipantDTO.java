package com.ventry.Ventry.application.dto.booking;

import java.time.LocalDateTime;
import java.util.List;

public record ParticipantDTO(
    Long id,
    String firstName,
    String lastName,
    String email,
    String phone,
    LocalDateTime checkedInAt,
    LocalDateTime checkedOutAt,
    List<BookedPackageDTO> bookedPackages
) {}
