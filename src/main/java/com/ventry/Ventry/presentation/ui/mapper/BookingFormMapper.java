package com.ventry.Ventry.presentation.ui.mapper;

import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateCustomerDTO;
import com.ventry.Ventry.application.dto.event.EventSummaryDTO;
import com.ventry.Ventry.presentation.ui.form.BookingForm;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface BookingFormMapper {

    @Mapping(target = "eventId", source = "eventId")
    @Mapping(target = "customer", expression = "java(mapCustomer(form))")
    @Mapping(target = "numberOfParticipants", source = "participants")
    @Mapping(target = "numberOfPackages", source = "additionalPackageAmount")
    @Mapping(target = "paymentMethod", constant = "Visa")
    CreateBookingDTO toDto(BookingForm form);

    default CreateCustomerDTO mapCustomer(BookingForm form) {
        return new CreateCustomerDTO(
                form.getFirstName(),
                form.getLastName(),
                form.getEmail(),
                form.getPhone(),
                form.getAddress(),
                form.getCity(),
                form.getState(),
                form.getZip(),
                form.getCountry()
        );
    }

    @Mapping(target = "eventId", source = "id")
    @Mapping(target = "eventName", source = "name")
    @Mapping(target = "eventOrganizer", source = "organizer")
    @Mapping(target = "eventDescription", source = "description")
    @Mapping(target = "eventCategory", source = "category")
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
    @Mapping(target = "eventAdditionalPackage", source = "additionalPackage")
    @Mapping(target = "eventAdditionalPackagePrice", source = "additionalPackagePrice")
    @Mapping(target = "price", source = "price")
    @Mapping(target = "participantPrice", source = "price")
    @Mapping(target = "firstName", ignore = true)
    @Mapping(target = "lastName", ignore = true)
    @Mapping(target = "email", ignore = true)
    @Mapping(target = "phone", ignore = true)
    @Mapping(target = "address", ignore = true)
    @Mapping(target = "city", ignore = true)
    @Mapping(target = "state", ignore = true)
    @Mapping(target = "zip", ignore = true)
    @Mapping(target = "country", ignore = true)
    @Mapping(target = "participants", ignore = true)
    @Mapping(target = "additionalPackageAmount", ignore = true)
    @Mapping(target = "packagePrice", ignore = true)
    void populateEventFields(@MappingTarget BookingForm form, EventSummaryDTO eventSummary);
}
