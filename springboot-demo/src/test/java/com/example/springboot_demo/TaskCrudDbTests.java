package com.example.springboot_demo;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

/**
 * Full database CRUD tests against the in-memory H2 DB.
 * @Transactional rolls back after every test, so the seed data stays untouched.
 */
@SpringBootTest
@Transactional
class TaskCrudDbTests {

    @Autowired
    TaskRepository repo;

    // ---------- CREATE ----------
    @Test
    void createSingle() {
        Task saved = repo.save(new Task("create me", false));

        assertNotNull(saved.getId());
        assertEquals("create me", saved.getTitle());
        assertFalse(saved.isDone());
    }

    @Test
    void createMany() {
        long before = repo.count();
        repo.saveAll(List.of(new Task("a", false), new Task("b", true), new Task("c", false)));

        assertEquals(before + 3, repo.count());
    }

    // ---------- READ ----------
    @Test
    void readById() {
        Task saved = repo.save(new Task("read me", true));

        Task found = repo.findById(saved.getId()).orElseThrow();
        assertEquals("read me", found.getTitle());
        assertTrue(found.isDone());
    }

    @Test
    void readByIdMissingIsEmpty() {
        assertTrue(repo.findById(999_999L).isEmpty());
        assertFalse(repo.existsById(999_999L));
    }

    @Test
    void readAllContainsSeedData() {
        List<Task> all = repo.findAll();

        assertTrue(all.size() >= 5);
        assertTrue(all.stream().anyMatch(t -> t.getTitle().equals("Learn Spring Boot")));
    }

    @Test
    void readByDoneFlag() {
        repo.save(new Task("pending one", false));

        assertTrue(repo.findByDone(false).stream().anyMatch(t -> t.getTitle().equals("pending one")));
        assertTrue(repo.findByDone(true).stream().noneMatch(t -> t.getTitle().equals("pending one")));
    }

    // ---------- UPDATE ----------
    @Test
    void updateTask() {
        Task saved = repo.save(new Task("old title", false));

        saved.setTitle("new title");
        saved.setDone(true);
        repo.saveAndFlush(saved);

        Task reloaded = repo.findById(saved.getId()).orElseThrow();
        assertEquals("new title", reloaded.getTitle());
        assertTrue(reloaded.isDone());
    }

    @Test
    void updateKeepsSameId() {
        Task saved = repo.save(new Task("same id", false));
        Long id = saved.getId();
        long before = repo.count();

        saved.setDone(true);
        repo.saveAndFlush(saved);

        assertEquals(id, saved.getId());
        assertEquals(before, repo.count());
    }

    // ---------- DELETE ----------
    @Test
    void deleteById() {
        Task saved = repo.save(new Task("delete me", false));

        repo.deleteById(saved.getId());
        repo.flush();

        assertFalse(repo.existsById(saved.getId()));
    }

    @Test
    void deleteEntity() {
        Task saved = repo.save(new Task("delete entity", false));
        long before = repo.count();

        repo.delete(saved);
        repo.flush();

        assertEquals(before - 1, repo.count());
    }

    @Test
    void deleteAllEmptiesTable() {
        repo.deleteAll();
        repo.flush();

        assertEquals(0, repo.count());
        assertTrue(repo.findAll().isEmpty());
    }
}
