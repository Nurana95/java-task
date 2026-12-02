package com.example.demo.mapper;

import com.example.demo.dto.Response.User.AllUserResponseDto;
import com.example.demo.dto.Response.User.UserResponseDto;
import com.example.demo.dto.request.User.AddUserRequestDto;
import com.example.demo.entity.User.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {


    public UserEntity toEntityFromAddUserRequestDto(AddUserRequestDto requestDto) {
        UserEntity entity = new UserEntity();
        entity.setUsername(requestDto.getUsername().trim().toLowerCase());
        entity.setPassword(requestDto.getPassword());
        entity.setEmail(requestDto.getEmail().trim().toLowerCase());
        entity.setFirstName(null);
        entity.setLastName(null);

        return entity;
    }

    public UserResponseDto toUserResponseDtoFromEntity(UserEntity entity) {
        return new UserResponseDto(
                entity.getId(),
                entity.getUsername(),
                entity.getEmail(),
                entity.getFirstName(),
                entity.getLastName()
        );
    }

    public AllUserResponseDto toAllUserResponseDtoFromEntity(UserEntity entity) {
        return new AllUserResponseDto(
                entity.getId(),
                entity.getUsername(),
                entity.getEmail()
        );
    }
}