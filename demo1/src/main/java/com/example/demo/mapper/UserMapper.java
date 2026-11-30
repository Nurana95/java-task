package com.example.demo.mapper;

import com.example.demo.dto.Response.User.AllUserResponseDto;
import com.example.demo.dto.Response.User.UserResponseDto;
import com.example.demo.dto.request.User.AddUserRequestDto;
import com.example.demo.entity.User.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserConverter {

    public AllUserResponseDto toAllUserResponseDtoFromEntity(UserEntity user) {
        return new AllUserResponseDto(user.getId(), user.getUsername(), user.getEmail());
    }

    public UserResponseDto toUserResponseDtoFromEntity(UserEntity user) {
        return new UserResponseDto(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.isEnabled()
        );
    }

    public UserEntity toEntityFromCreateRequestDto(AddUserRequestDto requestDto) {
        UserEntity entity = new UserEntity();
        entity.setUsername(requestDto.getUsername().trim());
        entity.setEmail(requestDto.getEmail().trim());
        entity.setPassword(requestDto.getPassword()); // шифруется в сервисе
        entity.setEnabled(true); // иначе новый пользователь будет неактивным
        return entity;
    }
}
