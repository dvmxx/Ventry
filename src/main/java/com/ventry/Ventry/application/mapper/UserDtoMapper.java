package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.user.UserDTO;
import com.ventry.Ventry.domain.user.User;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface UserDtoMapper {
    UserDTO toDto(User user);
    List<UserDTO> toDtoList(List<User> users);
}