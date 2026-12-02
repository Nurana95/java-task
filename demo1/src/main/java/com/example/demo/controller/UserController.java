package com.example.demo.controller;

import com.example.demo.dto.Response.User.AllUserResponseDto;
import com.example.demo.dto.Response.User.UserResponseDto;
import com.example.demo.dto.Response.Task.PageResponseDto;
import com.example.demo.dto.request.User.ChangePasswordRequestDto;
import com.example.demo.dto.request.User.UpdateUserRequestDto;
import com.example.demo.dto.request.User.AddUserRequestDto;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void saveUser(@RequestBody @Valid AddUserRequestDto requestDto) {
        service.saveUser(requestDto);
    }

    @PutMapping("/{id}")
    public void updateUser(
            @PathVariable Integer id,
            @RequestBody @Valid UpdateUserRequestDto requestDto
    ) {
        service.updateUser(id, requestDto);
    }

    @GetMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public PageResponseDto<AllUserResponseDto> getAll(
            @RequestParam(defaultValue = "0")  int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize
    ) {
        return service.getAll(pageNumber, pageSize);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUserById(@PathVariable Integer id) {
        service.deleteUserById(id);
    }

    @PatchMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void activateUserById(@PathVariable Integer id) {
        service.activateUserById(id);
    }

    @PatchMapping("/password/{id}")
    public void changePassword(
            @PathVariable Integer id,
            @RequestBody @Valid ChangePasswordRequestDto requestDto
    ) {
        service.changePassword(id, requestDto);
    }

    @GetMapping("/{id}")
    public UserResponseDto getUserById(@PathVariable Integer id) {
        return service.getUserById(id);
    }
}