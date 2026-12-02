package com.example.demo.dto.Response.User;


import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponseDto {
    Integer id;
    String username;
    String email;
    String firstName;
    String lastName;
}