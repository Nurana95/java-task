package com.example.demo.service;

import com.example.demo.dto.Response.RoleResponseDto;
import com.example.demo.dto.request.CreateRoleRequestDto;
import com.example.demo.entity.Role.RoleEntity;
import com.example.demo.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public void save(CreateRoleRequestDto requestDto) {
        RoleEntity entity = new RoleEntity();
        entity.setAuthority(requestDto.getRoleName());
        roleRepository.save(entity);
    }

    public List<RoleResponseDto> getAll() {
        return roleRepository.findAll().stream()
                .map(entity -> new RoleResponseDto(entity.getAuthority()))
                .toList();
    }
}