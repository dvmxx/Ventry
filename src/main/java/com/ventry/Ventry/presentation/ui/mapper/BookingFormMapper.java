package com.ventry.Ventry.presentation.ui.mapper;

import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateCustomerDTO;
import com.ventry.Ventry.application.dto.booking.CreateParticipantDTO;
import com.ventry.Ventry.application.dto.event.EventSummaryDTO;
import com.ventry.Ventry.presentation.ui.form.BookingForm;
import com.ventry.Ventry.presentation.ui.form.ParticipantForm;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface BookingFormMapper {

    @Mapping(target = "eventId", source = "eventId")
    @Mapping(target = "customer", source = "customer")
    @Mapping(target = "participants", source = "participants")
    @Mapping(target = "selectedPathDifficulty", ignore = true)
    CreateBookingDTO toDto(BookingForm form);

    @Mapping(target = "additionalPackageIds", source = "selectedPackages")
    @Mapping(target = "email", ignore = true)
    @Mapping(target = "phone", ignore = true)
    CreateParticipantDTO toCreateParticipantDto(ParticipantForm form);

    // This method populates the display fields for the event in the booking form
    @Mapping(target = "eventId", source = "id")
    @Mapping(target = "eventName", source = "name")
    @Mapping(target = "eventOrganizer", source = "organizer")
    @Mapping(target = "eventDescription", source = "description")
    @Mapping(target = "eventCategoryId", ignore = true)
    @Mapping(target = "eventStartDate", source = "startDate")
    @Mapping(target = "eventStartTime", source = "startTime")
    @Mapping(target = "eventEndDate", source = "endDate")
    @Mapping(target = "eventEndTime", source = "endTime")
    @Mapping(target = "eventDuration", source = "duration")
    @Mapping(target = "eventLocation", source = "location")
    @Mapping(target = "eventMaxParticipants", source = "maxParticipants")
    @Mapping(target = "eventFreeParticipants", source = "availableCapacity")
    @Mapping(target = "eventPrice", source = "price")
    @Mapping(target = "eventRequirement", source = "requirement")
    @Mapping(target = "eventEquipment", source = "equipment")
    @Mapping(target = "eventAdditionalPackageIds", ignore = true) // Additional packages are fetched separately
    @Mapping(target = "price", source = "price")
    @Mapping(target = "participantPrice", source = "price")
    @Mapping(target = "customer", ignore = true) // Customer details are not part of event summary
    @Mapping(target = "participants", ignore = true) // Participants are not part of event summary
    @Mapping(target = "packagePrice", ignore = true) // Package price is calculated dynamically
    void populateEventFields(@MappingTarget BookingForm form, EventSummaryDTO eventSummary);
}
