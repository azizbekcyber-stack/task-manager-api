package com.azizbek.taskmanager.controller;

import com.azizbek.taskmanager.dto.user.UserCreateRequest;
import com.azizbek.taskmanager.dto.user.UserResponse;
import com.azizbek.taskmanager.dto.user.UserUpdateRequest;
import com.azizbek.taskmanager.mapper.UserMapper;
import com.azizbek.taskmanager.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public UserResponse create(@Valid @RequestBody UserCreateRequest req) {
        return UserMapper.toResponse(userService.create(req));
    }

    @GetMapping("/{id}")
    public UserResponse get(@PathVariable UUID id) {
        return UserMapper.toResponse(userService.get(id));
    }

    @GetMapping
    public Page<UserResponse> list(@PageableDefault(size = 10) Pageable pageable) {
        return userService.list(pageable).map(UserMapper::toResponse);
    }

    @PutMapping("/{id}")
    public UserResponse update(@PathVariable UUID id, @Valid @RequestBody UserUpdateRequest req) {
        return UserMapper.toResponse(userService.update(id, req));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        userService.delete(id);
    }
}
