package org.example.backend.mappers;

import org.example.backend.dtos.UserRegistrationDto;
import org.example.backend.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "tasks", ignore = true)
    @Mapping(target = "password", ignore = true)
    User userRegistrationDtoToUser(UserRegistrationDto userRegistrationDto);
}













