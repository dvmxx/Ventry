package com.ventry.Ventry.infrastructure.mapper;

import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.booking.Participant;
import com.ventry.Ventry.domain.booking.ParticipantId;
import com.ventry.Ventry.domain.event.AdditionalPackageId;
import com.ventry.Ventry.infrastructure.entity.BookedPackageEntity;
import com.ventry.Ventry.infrastructure.entity.ParticipantEntity;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {BookedPackageEntityMapper.class})
public interface ParticipantEntityMapper {

    @Mapping(target = "id", source = "id.value")
    ParticipantEntity toEntity(Participant domain);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "bookedPackages", ignore = true)
    Participant toDomain(ParticipantEntity entity);

    @AfterMapping
    default void mapBookedPackagesToDomain(ParticipantEntity entity, @MappingTarget Participant domain) {
        if (entity.getBookedPackages() != null) {
            for (BookedPackageEntity bookedPackageEntity : entity.getBookedPackages()) {
                AdditionalPackageId packageId = new AdditionalPackageId(bookedPackageEntity.getPackageId());
                domain.bookPackage(packageId, bookedPackageEntity.getPrice());
            }
        }
    }

    List<Participant> toDomainList(List<ParticipantEntity> entityList);

    List<ParticipantEntity> toEntityList(List<Participant> domainList);

    default ParticipantId mapToParticipantId(Long id) {
        return id != null ? new ParticipantId(id) : null;
    }

    default Long mapToLong(ParticipantId id) {
        return id != null ? id.value() : null;
    }
}
