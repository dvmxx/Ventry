package com.ventry.Ventry.infrastructure.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.ventry.Ventry.domain.customer.Customer;
import com.ventry.Ventry.domain.customer.CustomerId;
import com.ventry.Ventry.infrastructure.entity.CustomerEntity;

@Mapper(componentModel = "spring")
public interface CustomerEntityMapper {

    @Mapping(target = "userId", ignore = true)
    @Mapping(target = "id", ignore = true)
    CustomerEntity toEntity(Customer domain);

    @Mapping(target = "id", expression = "java(mapToCustomerId(entity.getId()))")
    Customer toDomain(CustomerEntity entity);

    default CustomerId mapToCustomerId(Long id) {
        return id != null ? new CustomerId(id) : null;
    }

    default Long mapToLong(CustomerId customerId) {
        return customerId != null ? customerId.value() : null;
    }
}