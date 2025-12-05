package com.ventry.Ventry.presentation.ui.mapper;

import com.ventry.Ventry.application.dto.booking.ParticipantDTO;
import com.ventry.Ventry.application.dto.event.CreateEventDTO;
import com.ventry.Ventry.presentation.ui.form.CheckInParticipantForm;
import com.ventry.Ventry.presentation.ui.form.EventForm;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ParticipantFormMapper {

    //Form to DTO
    ParticipantDTO toDto(CheckInParticipantForm form);
    List<ParticipantDTO> toDtoList(List<CheckInParticipantForm> formList);

    //DTO to Form
    CheckInParticipantForm toForm(ParticipantDTO dto);
    List<CheckInParticipantForm> toFormList(List<ParticipantDTO> dtoList);

}
