package com.ventry.Ventry.infrastructure.mapper;

import com.ventry.Ventry.domain.booking.BookedPackage;
import com.ventry.Ventry.domain.event.AdditionalPackageId;
import com.ventry.Ventry.infrastructure.entity.BookedPackageEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BookedPackageEntityMapper {

    @Mapping(target = "packageId", source = "packageId")
    @Mapping(target = "price", source = "price")
    BookedPackageEntity toEntity(BookedPackage domain);

    @Mapping(target = "packageId", source = "packageId")
    @Mapping(target = "price", source = "price")
    BookedPackage toDomain(BookedPackageEntity entity);

    List<BookedPackage> toDomainList(List<BookedPackageEntity> entityList);

    List<BookedPackageEntity> toEntityList(List<BookedPackage> domainList);

    default AdditionalPackageId mapToAdditionalPackageId(Long id) {
        return id != null ? new AdditionalPackageId(id) : null;
    }

    default Long mapToLong(AdditionalPackageId id) {
        return id != null ? id.value() : null;
    }
}
