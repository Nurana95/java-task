package com.example.demo.controller;

import com.example.demo.dto.Response.RoleResponseDto;
import com.example.demo.dto.request.CreateRoleRequestDto;
import com.example.demo.service.RoleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {
    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping
    public void save(@RequestBody CreateRoleRequestDto requestDto) {
        roleService.save(requestDto);
    }

    @GetMapping
    public List<RoleResponseDto> getAll() {
        return roleService.getAll();
    }
}