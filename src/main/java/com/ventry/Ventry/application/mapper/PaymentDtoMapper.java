
package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.payment.PaymentResponseDTO;
import com.ventry.Ventry.domain.payment.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentDtoMapper {

    @Mapping(source = "id.value", target = "paymentId")
    @Mapping(source = "bookingId.value", target = "bookingId")
    @Mapping(source = "updatedAt", target = "processedAt")
    @Mapping(target = "message", constant = "Payment processed successfully")
    PaymentResponseDTO toResponse(Payment payment);
}
