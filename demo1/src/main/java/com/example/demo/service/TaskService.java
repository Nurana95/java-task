package com.example.demo.service;

import com.example.demo.dto.AllTaskResponseDto;
import com.example.demo.dto.TaskResponseDto;
import com.example.demo.entity.TaskEntity;
import com.example.demo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {

        this.repository = repository;
    }


    public List<AllTaskResponseDto> getAll() {
        return repository.findAll().stream()
                .map(taskEntity -> new AllTaskResponseDto(
                        taskEntity.getId(),
                        taskEntity.getTitle(),
                        taskEntity.getTaskStatus()
                ))
                .collect(Collectors.toList());
    }
    public TaskResponseDto getById(Integer id) {
        TaskEntity taskEntity=repository.findById(id).get();
        return new TaskResponseDto(
                taskEntity.getId(),
                taskEntity.getTitle(),
                taskEntity.getDescription(),
                taskEntity.getTaskStatus(),
                taskEntity.getTaskPriority(),
                taskEntity.getTaskWeight(),
                taskEntity.getCreatedAt()
        );
    }



    public void saveTask(TaskEntity taskEntity){
        repository.save(taskEntity);
    }
    public void deleteByid(Integer id){
        repository.deleteById(id);
    }
    public void updateTask(Integer id){
        TaskEntity taskEntity =getById(id);
        taskEntity.getStatus(false);
        repository.save(taskEntity);
    }
}
