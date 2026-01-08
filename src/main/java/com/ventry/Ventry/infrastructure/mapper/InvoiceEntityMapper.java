package com.ventry.Ventry.infrastructure.mapper;

import com.ventry.Ventry.domain.invoice.Invoice;
import com.ventry.Ventry.infrastructure.entity.InvoiceEntity;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InvoiceEntityMapper {

    // Domain to Entity
    @Mapping(target = "id", source = "id.value")
    @Mapping(target = "paymentId", source = "paymentId.value")
    InvoiceEntity toEntity(Invoice domain);

    List<InvoiceEntity> toEntityList(List<Invoice> domains);

    // Entity to Domain
    @Mapping(target = "id.value", source = "id")
    @Mapping(target = "paymentId.value", source = "paymentId")
    Invoice toDomain(InvoiceEntity entity);

    List<Invoice> toDomainList(List<InvoiceEntity> entities);
}