package com.example.task.service;

import com.example.task.dto.*;
import com.example.task.entity.*;
import com.example.task.exception.TaskNotFoundException;
import com.example.task.repository.InMemoryTaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {
    private TaskService service;

    @BeforeEach
    void setUp() {
        service = new TaskService(new InMemoryTaskRepository());
    }

    @Test
    void createUpdateAndDelete() {
        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("First");
        TaskResponse created = service.create(request);
        assertNotNull(created.getId());
        assertEquals(TaskStatus.TODO, created.getStatus());
        assertEquals(TaskPriority.MEDIUM, created.getPriority());
        assertEquals(created.getCreatedAt(), created.getUpdatedAt());

        UpdateTaskRequest update = new UpdateTaskRequest();
        update.setTitle("Changed");
        update.setPriority(TaskPriority.HIGH);
        TaskResponse changed = service.update(created.getId(), update);
        assertEquals("Changed", changed.getTitle());
        assertEquals(created.getCreatedAt(), changed.getCreatedAt());
        assertEquals(TaskPriority.HIGH, changed.getPriority());
        assertEquals(TaskStatus.COMPLETED, service.updateStatus(created.getId(), TaskStatus.COMPLETED).getStatus());
        service.delete(created.getId());
        assertThrows(TaskNotFoundException.class, () -> service.get(created.getId()));
        assertThrows(TaskNotFoundException.class, () -> service.delete(created.getId()));
        assertThrows(TaskNotFoundException.class, () -> service.update(created.getId(), update));
        assertThrows(TaskNotFoundException.class, () -> service.updateStatus(created.getId(), TaskStatus.TODO));
    }

    @Test
    void filtersAndCountsTasks() {
        assertEquals(0, service.statistics().getTotal());
        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("Task");
        request.setPriority(TaskPriority.HIGH);
        service.create(request);
        TaskResponse second = service.create(request);
        service.updateStatus(second.getId(), TaskStatus.IN_PROGRESS);
        assertEquals(1, service.list(TaskStatus.TODO, TaskPriority.HIGH).size());
        assertEquals(0, service.list(null, TaskPriority.LOW).size());
        TaskStatisticsResponse stats = service.statistics();
        assertEquals(2, stats.getTotal());
        assertEquals(1, stats.getTodo());
        assertEquals(1, stats.getInProgress());
        assertEquals(0, stats.getCompleted());
    }
}
