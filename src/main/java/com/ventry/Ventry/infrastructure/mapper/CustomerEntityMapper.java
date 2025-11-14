package com.ventry.Ventry.infrastructure.mapper;

import com.ventry.Ventry.domain.booking.Customer;
import com.ventry.Ventry.infrastructure.entity.CustomerEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CustomerEntityMapper {

    @Mapping(target = "id", ignore = true)
    CustomerEntity toEntity(Customer domain);

    Customer toDomain(CustomerEntity entity);

    //Update-Methode for existing entities
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDomain(Customer domain, @MappingTarget CustomerEntity entity);
}
