package com.example.demo.dto;


import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Getter
@Setter
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponseDto {
    Integer id;
    String username;
    String email;
    String firstName;
    String LastName;
    boolean active;
}
