package com.example.demo.controller;

import com.example.demo.dto.Response.Task.AllTasksResponseDto;
import com.example.demo.dto.Response.Task.TaskResponseDto;
import com.example.demo.dto.request.Task.AddTaskRequestDto;
import com.example.demo.dto.Response.Task.PageResponseDto;
import com.example.demo.dto.request.Task.ChangeTaskStatusRequestDto;
import com.example.demo.dto.request.Task.UpdateTaskRequestDto;
import com.example.demo.entity.Task.TaskPriority;
import com.example.demo.entity.Task.TaskStatus;
import com.example.demo.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@RestController
// prinimaet http zapros i i vozvrawaet otvet  v Json stile zapros
@RequestMapping("/api/tasks")
//put k service ili adress k zaprosu

public class TaskController {
    //Prinimaet ot Clienta zapros
    // i vnedryaet v Service menyay ee loqiku

    private final TaskService service;
    public TaskController(TaskService service) {
        this.service = service;
    }
    // Dependency injection-
    //isplozovanie Service loqiku i mojem izmenit




    @GetMapping // obnovlenie dlya suwestvuyuwix dannix nujnomu metoda
    @PreAuthorize("hasRole('ROLE_USER')")
    // za bezopsanosnot,  tolko USers moqut smotrit i citat eto cast no ne menyat
    public PageResponseDto<AllTasksResponseDto> getAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            //filtracii i pagination
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) TaskStatus taskStatus,
            @RequestParam(required = false) TaskPriority taskPriority
    ) {
        return service.getAll(pageNumber, pageSize, taskStatus, taskPriority);
    }

    @GetMapping("/{id}")

    public TaskResponseDto getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping
   // otpravlyat dannix na server prinimaet zapros i peredeaet na service i soxnyaet v baze dannix

    @ResponseStatus(HttpStatus.CREATED)
    // rezultat kod otveta
    public void saveTask(@RequestBody @Valid AddTaskRequestDto requestDto) {
        service.saveTask(requestDto);
    }
// requestbody ctob polucit polya @valid proveryaet na pavila ctob polya ne bili pustimi



    @PatchMapping("/assignee/{id}/{assigneeId}")
    //casticnoqo obnovleniya
    public void changeAssignee(
            //prinimaet identifikator i novoqo ispolnitelya ctob obnovit
            @PathVariable Integer id,
            //poctolion mejdu vnewnimi zaprosom i nawim kodom
            @PathVariable Integer assigneeId)
    {
        service.changeAssignee(id, assigneeId);
    }

    @PatchMapping("/status/{id}")
    public void changeStatus(
            @PathVariable Integer id,
            @RequestBody @Valid ChangeTaskStatusRequestDto requestDto
    ) {
        service.changeTaskStatus(id, requestDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Integer id) {
        service.deleteById(id);
    }

    @PutMapping("/{id}")
    public void updateTask(@PathVariable Integer id,
                           @RequestBody @Valid UpdateTaskRequestDto requestDto) {
        service.updateTask(id, requestDto);
    }
}