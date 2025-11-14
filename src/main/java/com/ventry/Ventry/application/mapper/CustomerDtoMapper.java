package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.domain.dto.CustomerDTO;
import com.ventry.Ventry.domain.booking.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerDtoMapper {

    CustomerDTO toDTO(Customer domain);

    Customer toDomainFromDTO(CustomerDTO dto);

}
