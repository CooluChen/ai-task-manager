package com.example.task.repository;

import com.example.task.entity.Task;
import java.util.List;
import java.util.Optional;
import java.util.function.UnaryOperator;

public interface TaskRepository {
    Task save(Task task);
    Optional<Task> findById(String id);
    List<Task> findAll();
    Optional<Task> update(String id, UnaryOperator<Task> updater);
    boolean deleteById(String id);
}
