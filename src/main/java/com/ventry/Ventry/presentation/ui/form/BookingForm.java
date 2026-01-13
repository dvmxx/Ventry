package com.ventry.Ventry.presentation.ui.form;

import com.ventry.Ventry.application.dto.event.AdditionalPackageDTO;
import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class BookingForm {

    // Display Information
    private Long eventId;
    private String eventName;
    private String eventLocation;
    private String eventDescription;
    private String eventOrganizer;
    private Long eventCategoryId;
    private int eventMaxParticipants;
    private int eventFreeParticipants;
    private LocalDate eventStartDate;
    private LocalDate eventEndDate;
    private LocalTime eventStartTime;
    private LocalTime eventEndTime;
    private String eventDuration;
    private BigDecimal eventPrice;
    private String eventRequirement;
    private String eventEquipment;
    private List<Long> eventAdditionalPackageIds;

    @Valid
    private CustomerForm customer;

    @Valid
    @NotEmpty(message = "At least one participant is required")
    private List<ParticipantForm> participants;

    private BigDecimal price;
    private BigDecimal packagePrice;
    private BigDecimal participantPrice;

    public BookingEntity toBooking() {
        return new BookingEntity();
    }

}
