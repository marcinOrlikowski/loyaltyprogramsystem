package com.marcinorlikowski.loyaltyprogramsystem.mapper;

import com.marcinorlikowski.loyaltyprogramsystem.dto.CreateUserCommand;
import com.marcinorlikowski.loyaltyprogramsystem.dto.UserDto;
import com.marcinorlikowski.loyaltyprogramsystem.model.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);

    List<UserDto> toDto(List<User> users);

    User toEntity(CreateUserCommand createUserCommand);
}
