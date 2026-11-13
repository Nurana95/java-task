package com.example.demo.dto;

import com.example.demo.entity.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
public class AllTaskResponseDto {
    Integer id;
    String title;
    TaskStatus taskStatus;
}
