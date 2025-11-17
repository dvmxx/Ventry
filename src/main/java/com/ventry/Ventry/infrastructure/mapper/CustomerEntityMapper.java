package com.ventry.Ventry.infrastructure.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.ventry.Ventry.domain.booking.Customer;
import com.ventry.Ventry.infrastructure.entity.CustomerEntity;

@Mapper(componentModel = "spring")
public interface CustomerEntityMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "userId", ignore = true)
    CustomerEntity toEntity(Customer domain);

    @Mapping(source = "id", target = "customerNumber")
    Customer toDomain(CustomerEntity entity);
}