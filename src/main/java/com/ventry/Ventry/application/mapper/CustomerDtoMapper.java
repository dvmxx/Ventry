package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.booking.CreateCustomerDTO;
import com.ventry.Ventry.application.dto.booking.CustomerDTO;
import com.ventry.Ventry.domain.customer.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerDtoMapper {

    //Domain to DTO
    CustomerDTO toDto(Customer domain);

    //DTO to domain
    @Mapping(target = "id", ignore = true)
    Customer toDomain(CreateCustomerDTO dto);

    default com.ventry.Ventry.domain.customer.CustomerId mapToCustomerId(Long id) {
        return id != null ? new com.ventry.Ventry.domain.customer.CustomerId(id) : null;
    }

    default Long mapToLong(com.ventry.Ventry.domain.customer.CustomerId customerId) {
        return customerId != null ? customerId.value() : null;
    }
}
