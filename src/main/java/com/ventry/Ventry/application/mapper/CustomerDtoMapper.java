package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.booking.CreateCustomerDTO;
import com.ventry.Ventry.application.dto.booking.CustomerDTO;
import com.ventry.Ventry.domain.booking.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerDtoMapper {

    //Domain to DTO
    CustomerDTO toDto(Customer domain);

    //DTO to domain
    @Mapping(target = "customerNumber", ignore = true)
    Customer toDomain(CreateCustomerDTO dto);
}
