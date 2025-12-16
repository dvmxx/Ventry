package com.ventry.Ventry.infrastructure.mapper;

import org.mapstruct.Mapper;

import com.ventry.Ventry.domain.user.User;
import com.ventry.Ventry.infrastructure.entity.UserEntity;

@Mapper(componentModel = "spring")
public interface UserEntityMapper {

    UserEntity toEntity(User domain);

    User toDomain(UserEntity entity);
}
