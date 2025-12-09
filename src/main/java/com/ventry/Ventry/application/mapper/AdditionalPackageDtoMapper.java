package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.event.AdditionalPackageDTO;
import com.ventry.Ventry.application.dto.event.CreateAdditionalPackageDTO;
import com.ventry.Ventry.domain.event.AdditionalPackage;
import com.ventry.Ventry.domain.event.AdditionalPackageId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AdditionalPackageDtoMapper {

    AdditionalPackageDTO toDto(AdditionalPackage domain);

    List<AdditionalPackageDTO> toDtoList(List<AdditionalPackage> domainList);

    @Mapping(target = "id", expression = "java(null)")
    AdditionalPackage toDomain(CreateAdditionalPackageDTO dto);

    default AdditionalPackageId mapToAdditionalPackageId(Long id) {
        return id != null ? new AdditionalPackageId(id) : null;
    }

    default Long mapToLong(AdditionalPackageId id) {
        return id != null ? id.value() : null;
    }
}
