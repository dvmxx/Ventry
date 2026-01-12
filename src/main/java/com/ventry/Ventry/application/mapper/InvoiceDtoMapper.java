package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.invoice.InvoiceDTO;
import com.ventry.Ventry.domain.invoice.Invoice;
import com.ventry.Ventry.domain.invoice.InvoiceId;
import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.customer.CustomerId;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface InvoiceDtoMapper {

    InvoiceDtoMapper INSTANCE = Mappers.getMapper(InvoiceDtoMapper.class);

    @Mapping(source = "id", target = "id", qualifiedByName = "mapInvoiceId")
    @Mapping(source = "bookingId", target = "bookingId", qualifiedByName = "mapBookingId")
    @Mapping(source = "customerId", target = "customerId", qualifiedByName = "mapCustomerId")
    InvoiceDTO toDto(Invoice invoice);

    List<InvoiceDTO> toDtoList(List<Invoice> invoice);

    @Named("mapInvoiceId")
    default Long mapInvoiceId(InvoiceId id) {
        return id != null ? id.value() : null;
    }

    @Named("mapBookingId")
    default Long mapBookingId(BookingId id) {
        return id != null ? id.value() : null;
    }

    @Named("mapCustomerId")
    default Long mapCustomerId(CustomerId id) {
        return id != null ? id.value() : null;
    }
}