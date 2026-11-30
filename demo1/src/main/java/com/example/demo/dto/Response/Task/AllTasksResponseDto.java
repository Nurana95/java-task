package com.example.demo.dto.Response.Task;

import com.example.demo.entity.Task.TaskStatus;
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
