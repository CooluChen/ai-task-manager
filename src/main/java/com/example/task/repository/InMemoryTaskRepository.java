package com.example.task.repository;

import com.example.task.entity.Task;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.UnaryOperator;

@Repository
public class InMemoryTaskRepository implements TaskRepository {
    private final ConcurrentMap<String, Task> tasks = new ConcurrentHashMap<>();

    @Override
    public Task save(Task task) {
        if (tasks.putIfAbsent(task.getId(), task) != null) {
            throw new IllegalStateException("Task ID already exists");
        }
        return task;
    }

    @Override
    public Optional<Task> findById(String id) {
        return Optional.ofNullable(tasks.get(id));
    }

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }

    @Override
    public Optional<Task> update(String id, UnaryOperator<Task> updater) {
        return Optional.ofNullable(tasks.computeIfPresent(id, (key, task) -> updater.apply(task)));
    }

    @Override
    public boolean deleteById(String id) {
        return tasks.remove(id) != null;
    }
}
