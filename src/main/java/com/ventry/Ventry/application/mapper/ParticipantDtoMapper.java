package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.booking.CreateCustomerDTO;
import com.ventry.Ventry.application.dto.booking.CustomerDTO;
import com.ventry.Ventry.application.dto.booking.ParticipantDTO;
import com.ventry.Ventry.domain.booking.Participant;
import com.ventry.Ventry.domain.customer.Customer;
import com.ventry.Ventry.domain.customer.CustomerId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ParticipantDtoMapper {

    //Domain to DTO
    ParticipantDTO toDto(Participant domain);
    List<ParticipantDTO> toDtoList(List<Participant> domainList);

    //DTO to domain
    @Mapping(target = "bookingId", ignore = true)
    @Mapping(target = "equipmentReserved", ignore = true)
    @Mapping(target = "additionalPackageReserved", ignore = true)
    Participant toDomain(ParticipantDTO dto);
    List<Participant> toDomainList(List<ParticipantDTO> dtoList);

}
