package com.azizbek.taskmanager.mapper;

import com.azizbek.taskmanager.domain.Task;
import com.azizbek.taskmanager.dto.task.TaskResponse;

public final class TaskMapper {
    private TaskMapper() {}

    public static TaskResponse toResponse(Task task) {
        return TaskResponse.builder()
                .id(task.getId())
                .userId(task.getUser().getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .dueDate(task.getDueDate())
                .createdAt(task.getCreatedAt())
                .build();
    }
}
