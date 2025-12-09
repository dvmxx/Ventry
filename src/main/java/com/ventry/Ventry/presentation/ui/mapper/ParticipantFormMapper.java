package com.ventry.Ventry.presentation.ui.mapper;

import com.ventry.Ventry.application.dto.booking.ParticipantDTO;
import com.ventry.Ventry.presentation.ui.form.CheckInParticipantForm;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ParticipantFormMapper {

    @Mapping(target = "email", ignore = true)
    @Mapping(target = "phone", ignore = true)
    @Mapping(target = "checkedInAt", ignore = true)
    @Mapping(target = "checkedOutAt", ignore = true)
    @Mapping(target = "bookedPackages", ignore = true)
    @Mapping(target = "id", ignore = true)
    ParticipantDTO toDto(CheckInParticipantForm form);

    List<ParticipantDTO> toDtoList(List<CheckInParticipantForm> formList);

    //DTO to Form
    @Mapping(target = "present", ignore = true)
    CheckInParticipantForm toForm(ParticipantDTO dto);

    List<CheckInParticipantForm> toFormList(List<ParticipantDTO> dtoList);

}
