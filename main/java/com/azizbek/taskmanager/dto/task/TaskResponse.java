package com.azizbek.taskmanager.dto.task;

import com.azizbek.taskmanager.domain.TaskStatus;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

@Value
@Builder
public class TaskResponse {
    UUID id;
    UUID userId;
    String title;
    String description;
    TaskStatus status;
    LocalDate dueDate;
    OffsetDateTime createdAt;
}
