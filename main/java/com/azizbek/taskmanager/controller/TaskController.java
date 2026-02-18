package com.azizbek.taskmanager.controller;

import com.azizbek.taskmanager.domain.TaskStatus;
import com.azizbek.taskmanager.dto.task.TaskCreateRequest;
import com.azizbek.taskmanager.dto.task.TaskResponse;
import com.azizbek.taskmanager.dto.task.TaskUpdateRequest;
import com.azizbek.taskmanager.mapper.TaskMapper;
import com.azizbek.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping("/api/v1/users/{userId}/tasks")
    public TaskResponse createForUser(@PathVariable UUID userId, @Valid @RequestBody TaskCreateRequest req) {
        return TaskMapper.toResponse(taskService.createForUser(userId, req));
    }

    @GetMapping("/api/v1/users/{userId}/tasks")
    public Page<TaskResponse> listUserTasks(
            @PathVariable UUID userId,
            @RequestParam(required = false) TaskStatus status,
            @PageableDefault(size = 10) Pageable pageable
    ) {
        return taskService.listByUser(userId, status, pageable).map(TaskMapper::toResponse);
    }

    @GetMapping("/api/v1/tasks/{id}")
    public TaskResponse get(@PathVariable UUID id) {
        return TaskMapper.toResponse(taskService.get(id));
    }

    @PutMapping("/api/v1/tasks/{id}")
    public TaskResponse update(@PathVariable UUID id, @Valid @RequestBody TaskUpdateRequest req) {
        return TaskMapper.toResponse(taskService.update(id, req));
    }

    @DeleteMapping("/api/v1/tasks/{id}")
    public void delete(@PathVariable UUID id) {
        taskService.delete(id);
    }
}
