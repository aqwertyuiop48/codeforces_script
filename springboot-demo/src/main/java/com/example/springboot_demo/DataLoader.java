package com.example.springboot_demo;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Inserts dummy tasks at startup if the table is empty. */
@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner seedTasks(TaskRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.saveAll(List.of(
                        new Task("Learn Spring Boot", true),
                        new Task("Set up H2 database", true),
                        new Task("Write unit tests", false),
                        new Task("Configure GitHub Actions", false),
                        new Task("Deploy the app", false)));
            }
        };
    }
}
