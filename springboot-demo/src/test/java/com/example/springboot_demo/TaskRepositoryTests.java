package com.example.springboot_demo;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TaskRepositoryTests {

    @Autowired
    TaskRepository repo;

    @Test
    void seedDataIsLoaded() {
        assertTrue(repo.count() >= 5);
    }

    @Test
    void findByDoneFilters() {
        List<Task> done = repo.findByDone(true);
        assertFalse(done.isEmpty());
        assertTrue(done.stream().allMatch(Task::isDone));
    }

    @Test
    void saveAssignsId() {
        Task saved = repo.save(new Task("repo test", false));
        assertNotNull(saved.getId());
        repo.deleteById(saved.getId());
    }
}
