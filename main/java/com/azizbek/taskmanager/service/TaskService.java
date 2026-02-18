package com.azizbek.taskmanager.service;

import com.azizbek.taskmanager.domain.Task;
import com.azizbek.taskmanager.domain.TaskStatus;
import com.azizbek.taskmanager.domain.User;
import com.azizbek.taskmanager.dto.task.TaskCreateRequest;
import com.azizbek.taskmanager.dto.task.TaskUpdateRequest;
import com.azizbek.taskmanager.exception.NotFoundException;
import com.azizbek.taskmanager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserService userService;

    public Task createForUser(UUID userId, TaskCreateRequest req) {
        User user = userService.get(userId);

        Task task = Task.builder()
                .user(user)
                .title(req.getTitle())
                .description(req.getDescription())
                .status(TaskStatus.TODO)
                .dueDate(req.getDueDate())
                .build();

        return taskRepository.save(task);
    }

    public Task get(UUID id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Task not found: " + id));
    }

    public Page<Task> listByUser(UUID userId, TaskStatus status, Pageable pageable) {
        // Clean 404 for invalid userId
        userService.get(userId);

        if (status == null) {
            return taskRepository.findAllByUser_Id(userId, pageable);
        }
        return taskRepository.findAllByUser_IdAndStatus(userId, status, pageable);
    }

    public Task update(UUID id, TaskUpdateRequest req) {
        Task task = get(id);

        task.setTitle(req.getTitle());
        task.setDescription(req.getDescription());

        if (req.getStatus() != null) {
            task.setStatus(req.getStatus());
        }
        task.setDueDate(req.getDueDate());

        return taskRepository.save(task);
    }

    public void delete(UUID id) {
        Task task = get(id);
        taskRepository.delete(task);
    }
}
