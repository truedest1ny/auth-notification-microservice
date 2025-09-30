package com.kozel.auth.data;

import com.kozel.auth.data.entity.User;
import com.kozel.auth.service.dto.JwtResponseDto;
import com.kozel.auth.service.dto.UserCreateDto;
import com.kozel.auth.service.dto.UserDto;
import com.kozel.auth.service.dto.UserUpdateDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface DataMapper {

    UserDto toDto(User entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "login", ignore = true)
    void toEntity(UserUpdateDto dto, @MappingTarget User entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "firstName", ignore = true)
    @Mapping(target = "lastName", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "password", ignore = true)
    User toEntity(UserCreateDto dto);

    @Mapping(target = "token", source = "jwt")
    @Mapping(target = "id", source = "user.id")
    @Mapping(target = "login", source = "user.login")
    @Mapping(target = "role", source = "user.role")
    @Mapping(target = "type", ignore = true)
    JwtResponseDto toJwtResponseDto(String jwt, User user);
}
