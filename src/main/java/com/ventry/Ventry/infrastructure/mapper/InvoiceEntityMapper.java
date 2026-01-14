package com.ventry.Ventry.infrastructure.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.customer.CustomerId;
import com.ventry.Ventry.domain.invoice.Invoice;
import com.ventry.Ventry.domain.invoice.InvoiceId;
import com.ventry.Ventry.domain.payment.PaymentId;
import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import com.ventry.Ventry.infrastructure.entity.CustomerEntity;
import com.ventry.Ventry.infrastructure.entity.InvoiceEntity;

@Mapper(componentModel = "spring")
public interface InvoiceEntityMapper {

    @Mapping(source = "bookingId", target = "booking", qualifiedByName = "idToBookingEntity")
    @Mapping(source = "customerId", target = "customer", qualifiedByName = "idToCustomerEntity")
    @Mapping(source = "id.value", target = "id")
    @Mapping(source = "paymentId.value", target = "paymentId")
    @Mapping(source = "eventStartDate", target = "eventStartDate") // Handles LocalDateTime to LocalDate
    InvoiceEntity toEntity(Invoice domain);

    List<InvoiceEntity> toEntityList(List<Invoice> domain);

    @Mapping(source = "booking.id", target = "bookingId", qualifiedByName = "longToBookingId")
    @Mapping(source = "customer.id", target = "customerId", qualifiedByName = "longToCustomerId")
    @Mapping(source = "id", target = "id", qualifiedByName = "longToInvoiceId")
    @Mapping(source = "paymentId", target = "paymentId", qualifiedByName = "longToPaymentId")
    Invoice toDomain(InvoiceEntity entity);

    List<Invoice> toDomainList(List<InvoiceEntity> entity);

    @Named("idToBookingEntity")
    default BookingEntity idToBookingEntity(BookingId id) {
        if (id == null)
            return null;
        BookingEntity entity = new BookingEntity();
        entity.setId(id.value());
        return entity;
    }

    @Named("idToCustomerEntity")
    default CustomerEntity idToCustomerEntity(CustomerId id) {
        if (id == null)
            return null;
        CustomerEntity entity = new CustomerEntity();
        entity.setId(id.value());
        return entity;
    }

    @Named("longToBookingId")
    default BookingId longToBookingId(Long value) {
        return value != null ? new BookingId(value) : null;
    }

    @Named("longToCustomerId")
    default CustomerId longToCustomerId(Long value) {
        return value != null ? new CustomerId(value) : null;
    }

    @Named("longToInvoiceId")
    default InvoiceId longToInvoiceId(Long value) {
        return value != null ? new InvoiceId(value) : null;
    }

    @Named("longToPaymentId")
    default PaymentId longToPaymentId(Long value) {
        return value != null ? new PaymentId(value) : null;
    }
}