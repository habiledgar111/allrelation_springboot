package com.example.realtion.dto.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.example.realtion.dto.UserDTO;
import com.example.realtion.model.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDTO toDto(User user);
    User toEntity(UserDTO userDTO);
    List<UserDTO> toDto(List<User>user);
}
