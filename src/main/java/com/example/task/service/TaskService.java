package com.example.task.service;

import com.example.task.dto.*;
import com.example.task.entity.*;
import com.example.task.exception.TaskNotFoundException;
import com.example.task.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskResponse create(CreateTaskRequest request) {
        LocalDateTime now = LocalDateTime.now();
        Task task = new Task(UUID.randomUUID().toString(), request.getTitle(), request.getDescription(),
                TaskStatus.TODO, request.getPriority() == null ? TaskPriority.MEDIUM : request.getPriority(),
                request.getDueDate(), now, now);
        return new TaskResponse(repository.save(task));
    }

    public List<TaskResponse> list(TaskStatus status, TaskPriority priority) {
        return repository.findAll().stream()
                .filter(task -> status == null || task.getStatus() == status)
                .filter(task -> priority == null || task.getPriority() == priority)
                .sorted(Comparator.comparing(Task::getCreatedAt).reversed().thenComparing(Task::getId))
                .map(TaskResponse::new).collect(Collectors.toList());
    }

    public TaskResponse get(String id) {
        return new TaskResponse(repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id)));
    }

    public TaskResponse update(String id, UpdateTaskRequest request) {
        Task task = repository.update(id, old -> new Task(old.getId(), request.getTitle(),
                request.getDescription(), old.getStatus(),
                request.getPriority() == null ? TaskPriority.MEDIUM : request.getPriority(),
                request.getDueDate(), old.getCreatedAt(), LocalDateTime.now()))
                .orElseThrow(() -> new TaskNotFoundException(id));
        return new TaskResponse(task);
    }

    public TaskResponse updateStatus(String id, TaskStatus status) {
        Task task = repository.update(id, old -> new Task(old.getId(), old.getTitle(),
                old.getDescription(), status, old.getPriority(), old.getDueDate(),
                old.getCreatedAt(), LocalDateTime.now()))
                .orElseThrow(() -> new TaskNotFoundException(id));
        return new TaskResponse(task);
    }

    public void delete(String id) {
        if (!repository.deleteById(id)) {
            throw new TaskNotFoundException(id);
        }
    }

    public TaskStatisticsResponse statistics() {
        List<Task> tasks = repository.findAll();
        long todo = tasks.stream().filter(t -> t.getStatus() == TaskStatus.TODO).count();
        long progress = tasks.stream().filter(t -> t.getStatus() == TaskStatus.IN_PROGRESS).count();
        long completed = tasks.stream().filter(t -> t.getStatus() == TaskStatus.COMPLETED).count();
        return new TaskStatisticsResponse(tasks.size(), todo, progress, completed);
    }
}
