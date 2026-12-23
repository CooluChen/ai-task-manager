package com.example.task.repository;

import com.example.task.entity.*;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class InMemoryTaskRepositoryTest {
    @Test
    void storesUpdatesAndRemoves() {
        InMemoryTaskRepository repository = new InMemoryTaskRepository();
        LocalDateTime now = LocalDateTime.now();
        Task task = new Task("id", "Title", null, TaskStatus.TODO, TaskPriority.LOW, null, now, now);
        repository.save(task);
        assertThrows(IllegalStateException.class, () -> repository.save(task));
        assertEquals(task, repository.findById("id").get());
        assertEquals(1, repository.findAll().size());
        assertTrue(repository.update("id", old -> new Task(old.getId(), "New", null,
                old.getStatus(), old.getPriority(), null, now, now)).isPresent());
        assertEquals("New", repository.findById("id").get().getTitle());
        assertFalse(repository.update("missing", old -> old).isPresent());
        assertTrue(repository.deleteById("id"));
        assertFalse(repository.deleteById("id"));
        assertTrue(repository.findAll().isEmpty());
    }
}
