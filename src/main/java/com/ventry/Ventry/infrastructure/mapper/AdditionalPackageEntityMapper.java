package com.ventry.Ventry.infrastructure.mapper;

import com.ventry.Ventry.domain.event.AdditionalPackage;
import com.ventry.Ventry.domain.event.AdditionalPackageId;
import com.ventry.Ventry.infrastructure.entity.AdditionalPackageEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AdditionalPackageEntityMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "price", source = "price")
    AdditionalPackageEntity toEntity(AdditionalPackage domain);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "price", source = "price")
    AdditionalPackage toDomain(AdditionalPackageEntity entity);

    List<AdditionalPackage> toDomainList(List<AdditionalPackageEntity> entityList);

    default AdditionalPackageId mapToAdditionalPackageId(Long id) {
        return id != null ? new AdditionalPackageId(id) : null;
    }

    default Long mapToLong(AdditionalPackageId id) {
        return id != null ? id.value() : null;
    }
}
