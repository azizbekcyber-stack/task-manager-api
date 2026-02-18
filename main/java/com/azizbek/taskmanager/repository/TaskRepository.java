package com.azizbek.taskmanager.repository;

import com.azizbek.taskmanager.domain.Task;
import com.azizbek.taskmanager.domain.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {
    Page<Task> findAllByUser_Id(UUID userId, Pageable pageable);
    Page<Task> findAllByUser_IdAndStatus(UUID userId, TaskStatus status, Pageable pageable);
}
