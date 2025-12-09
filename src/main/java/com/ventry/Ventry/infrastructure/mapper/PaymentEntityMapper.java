package com.ventry.Ventry.infrastructure.mapper;

import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.payment.Payment;
import com.ventry.Ventry.domain.payment.PaymentId;
import com.ventry.Ventry.infrastructure.entity.PaymentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentEntityMapper {

    @Mapping(target = "id", expression = "java(mapToPaymentId(entity.getId()))")
    @Mapping(target = "bookingId", expression = "java(mapToBookingId(entity.getBookingId()))")
    Payment toDomain(PaymentEntity entity);

    @Mapping(target = "id", expression = "java(mapToLong(domain.getId()))")
    @Mapping(target = "bookingId", expression = "java(mapToLong(domain.getBookingId()))")
    PaymentEntity toEntity(Payment domain);

    default PaymentId mapToPaymentId(Long id) {
        return id != null ? new PaymentId(id) : null;
    }

    default Long mapToLong(PaymentId paymentId) {
        return paymentId != null ? paymentId.value() : null;
    }

    default BookingId mapToBookingId(Long id) {
        return id != null ? new BookingId(id) : null;
    }

    default Long mapToLong(BookingId bookingId) {
        return bookingId != null ? bookingId.value() : null;
    }
}
