package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.booking.ParticipantDTO;
import com.ventry.Ventry.domain.booking.Participant;
import com.ventry.Ventry.domain.booking.ParticipantId;
import com.ventry.Ventry.domain.event.AdditionalPackageId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {AdditionalPackageDtoMapper.class})
public interface ParticipantDtoMapper {

    //Domain to DTO
    ParticipantDTO toDto(Participant domain);
    List<ParticipantDTO> toDtoList(List<Participant> domainList);

    //DTO to domain
    Participant toDomain(ParticipantDTO dto);
    List<Participant> toDomainList(List<ParticipantDTO> dtoList);

    default Long map(ParticipantId value) {
        return value != null ? value.value() : null;
    }

    default ParticipantId mapParticipantId(Long value) {
        return value != null ? new ParticipantId(value) : null;
    }
}

