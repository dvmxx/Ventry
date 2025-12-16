package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.user.UserDTO;
import com.ventry.Ventry.infrastructure.entity.UserEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserDtoMapper {

    //Entity to DTO (read and display)
    UserDTO toDto(UserEntity entity);

    //List mapping
    List<UserDTO> toDtoList(List<UserEntity> entities);
}
