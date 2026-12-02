package com.example.demo.service;

import com.example.demo.dto.Response.Task.AllTasksResponseDto;
import com.example.demo.dto.request.Task.ChangeTaskStatusRequestDto;
import com.example.demo.dto.request.Task.UpdateTaskRequestDto;
import com.example.demo.entity.User.UserEntity;
import com.example.demo.dto.Response.Task.TaskResponseDto;
import com.example.demo.dto.request.Task.AddTaskRequestDto;
import com.example.demo.dto.Response.Task.PageResponseDto;
import com.example.demo.entity.Task.TaskEntity;
import com.example.demo.entity.Task.TaskPriority;
import com.example.demo.entity.Task.TaskStatus;
import com.example.demo.exception.task.*;
import com.example.demo.exception.user.InvalidAssignmentException;
import com.example.demo.mapper.TaskMapper;
import com.example.demo.repository.TaskRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.specification.TaskSpecification;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;



@Service
//@Service: Spring создаёт этот класс и хранит в контейнере.
@Slf4j
//@Slf4j: даёт готовый log
public class TaskService {
    private final TaskRepository repository;
    private final TaskMapper converter;
    private final UserService userService;

    public TaskService(TaskRepository repository, TaskMapper converter, UserService userService) {
        this.repository = repository;
        this.converter = converter;
        this.userService = userService;
    }

    @Transactional(readOnly = true)
    //Это подсказка для Spring и Hibernate, что можно не отслеживать изменения,
    // так работает быстрее. Транзакция также нужна,
    // чтобы ленивые связи можно было загружать внутри метода.
    public PageResponseDto<AllTasksResponseDto> getAll(
            int pageNumber,
            int pageSize,
            TaskStatus taskStatus,
            TaskPriority taskPriority
    ) {

        Pageable pageable = PageRequest.of(
                pageNumber,
                pageSize,
                Sort.by(Sort.Direction.DESC, "id")
        );
        Specification<TaskEntity> specification = Specification.allOf(
                TaskSpecification.isActive(),
                TaskSpecification.hasTaskStatus(taskStatus),
                TaskSpecification.hasTaskPriority(taskPriority)
        );

        Page<TaskEntity> page = repository.findAll(specification, pageable);
        List<AllTasksResponseDto> elements = page.getContent()
                //page.getContent() берёт список задач этой страницы
                .stream()
                .map(converter::toAllTasksResponseDtoFromEntity)
                .toList();

        return new PageResponseDto<>(
                elements,
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.hasNext()
        );
    }

    @Transactional(readOnly = true)
    public TaskResponseDto getById(Integer id) {
        TaskEntity taskEntity = getEntityById(id);
        return converter.toTaskResponseDtoFromEntity(taskEntity);
    }


    public void changeAssignee(Integer id, Integer newAssigneeId) {
        TaskEntity taskEntity = getEntityById(id);

        if(taskEntity.getAssignee().getId().equals(newAssigneeId)) {
            throw new InvalidTaskAssignmentException("Invalid task assignment");
        }

        if(taskEntity.getTaskStatus().equals(TaskStatus.DONE) || !taskEntity.getStatus()) {
            throw new InvalidTaskModificationException("Invalid task modification");
        }

        UserEntity userEntity = userService.getUserEntityById(newAssigneeId);
        taskEntity.setAssignee(userEntity);

        repository.save(taskEntity);
    }

    public void changeTaskStatus(Integer id, ChangeTaskStatusRequestDto requestDto) {
        TaskEntity taskEntity = getEntityById(id);

        if(taskEntity.getTaskStatus().equals(TaskStatus.DONE) || !taskEntity.getStatus()) {
            throw new InvalidTaskModificationException("Invalid task modification");
        }

        taskEntity.setTaskStatus(requestDto.getTaskStatus());
        repository.save(taskEntity);
    }

    public void saveTask(AddTaskRequestDto requestDto) {
        log.debug("Task saving, title={}", requestDto.getTitle());

        UserEntity createdBy = userService.getUserEntityById(requestDto.getCreatedBy());
        UserEntity assignee = userService.getUserEntityById(requestDto.getAssigneeId());

        if(repository.existsByTitleIgnoreCase(requestDto.getTitle())) {
            log.warn("Task already exists, title={}", requestDto.getTitle());
            throw new TaskAlreadyExistsException("Task already exists");
        }

        TaskEntity convertedEntity = converter.toEntityFromAddTaskRequestDto(requestDto);
        convertedEntity.setCreatedBy(createdBy);
        convertedEntity.setAssignee(assignee);

        TaskEntity entity = repository.save(convertedEntity);
        log.info("Task created, id={}", entity.getId());
    }

    public void deleteById(Integer id) {
        log.debug("Task deleting, id={}", id);
        TaskEntity entity = getEntityById(id);

        if(entity.getStatus().equals(false)) {
            log.warn("Task already deleted, id={}", id);
            throw new TaskAlreadyDeletedException("Task already deleted");
        }

        entity.setStatus(false);
        repository.save(entity);
        log.info("Task deleted, id={}", id);
    }

    public void updateTask(Integer id, UpdateTaskRequestDto requestDto) {
        log.debug("Task updating, id={}", id);
        TaskEntity entity = getEntityById(id);

        if(repository.existsByTitleIgnoreCaseAndIdNot(requestDto.getTitle(), id)) {
            log.warn("Task already exists, id={}, title={}", id, requestDto.getTitle());
            throw new TaskAlreadyExistsException("Task already exists");
        }

        if(!entity.getStatus() || entity.getTaskStatus().equals(TaskStatus.DONE)) {
            log.warn("Task modification failed, id={}, status={}, taskStatus={}",
                    id, entity.getStatus(), entity.getTaskStatus());
            throw new InvalidTaskModificationException("Invalid task modification");
        }

        entity.setTitle(requestDto.getTitle().trim());
        entity.setDescription(requestDto.getDescription().trim());
        entity.setTaskPriority(requestDto.getTaskPriority());
        entity.setTaskWeight(requestDto.getTaskWeight());

        repository.save(entity);
        log.info("Task updated, id={}", id);
    }

    private TaskEntity getEntityById(Integer id) {
        return repository.findByIdAndStatusTrue(id)
                .orElseThrow(() -> {
                    log.warn("Task not found, id={}", id);
                    return new TaskNotFoundException("Task not found");
                });
    }
}