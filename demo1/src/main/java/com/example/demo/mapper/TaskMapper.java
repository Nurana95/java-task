package com.example.demo.mapper;

import com.example.demo.dto.Response.Task.AllTaskResponseDto;
import com.example.demo.dto.Response.Task.TaskResponseDto;
import com.example.demo.dto.request.Task.AddTaskRequestDto;
import com.example.demo.entity.Task.TaskEntity;
import com.example.demo.entity.Task.TaskStatus;
import org.springframework.stereotype.Component;

@Component
public class TaskConverter {   private final UserMapper userMapper;

    public TaskConverter (TaskConverter  userMapper) {
        this.userMapper = userMapper;
    }

    public TaskResponseDto toTaskResponseDtoFromEntity(TaskEntity taskEntity) {
        return new TaskResponseDto(
                taskEntity.getId(),
                taskEntity.getTitle(),
                taskEntity.getDescription(),
                taskEntity.getTaskStatus(),
                taskEntity.getTaskPriority(),
                taskEntity.getTaskWeight(),
                taskEntity.getCreatedAt(),
                userMapper.toUserResponseDtoFromEntity(taskEntity.getCreatedBy()),
                userMapper.toUserResponseDtoFromEntity(taskEntity.getAssignee())
        );
    }

    public AllTasksResponseDto toAllTasksResponseDtoFromEntity(TaskEntity taskEntity) {
        return new AllTasksResponseDto(
                taskEntity.getId(),
                taskEntity.getTitle(),
                taskEntity.getTaskStatus(),
                userMapper.toAllUserResponseDtoFromEntity(taskEntity.getCreatedBy()),
                userMapper.toAllUserResponseDtoFromEntity(taskEntity.getAssignee())
        );
    }

    public TaskEntity toEntityFromAddTaskRequestDto(AddTaskRequestDto requestDto) {
        TaskEntity entity = new TaskEntity();
        Short taskWeight = requestDto.getTaskWeight() == null ? 0 : requestDto.getTaskWeight();

        entity.setTitle(requestDto.getTitle().trim());
        entity.setDescription(requestDto.getDescription().trim());
        entity.setTaskStatus(TaskStatus.TODO);
        entity.setTaskPriority(requestDto.getTaskPriority());
        entity.setTaskWeight(taskWeight);
        entity.setStatus(true);

        return entity;
    }
}