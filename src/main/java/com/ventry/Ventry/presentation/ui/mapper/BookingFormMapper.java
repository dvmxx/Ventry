package com.ventry.Ventry.presentation.ui.mapper;

import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateCustomerDTO;
import com.ventry.Ventry.presentation.ui.form.BookingForm;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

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
}
