package com.example.springboot_demo;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class TaskControllerTests {

    @Autowired
    MockMvc mvc;

    @Test
    void hello() throws Exception {
        mvc.perform(get("/api/tasks/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello, Spring Boot!"));
    }

    @Test
    void listReturnsSeedData() throws Exception {
        mvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", greaterThanOrEqualTo(5)));
    }

    @Test
    void filterByDone() throws Exception {
        mvc.perform(get("/api/tasks").param("done", "true"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].done", everyItem(is(true))));
    }

    @Test
    void createUpdateDelete() throws Exception {
        String res = mvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"new task\",\"done\":false}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("new task"))
                .andReturn().getResponse().getContentAsString();
        String id = res.replaceAll(".*\"id\":(\\d+).*", "$1");

        mvc.perform(put("/api/tasks/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"updated\",\"done\":true}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.done").value(true));

        mvc.perform(delete("/api/tasks/" + id)).andExpect(status().isNoContent());
        mvc.perform(get("/api/tasks/" + id)).andExpect(status().isNotFound());
    }

    @Test
    void unknownIdIs404() throws Exception {
        mvc.perform(get("/api/tasks/999999")).andExpect(status().isNotFound());
        mvc.perform(delete("/api/tasks/999999")).andExpect(status().isNotFound());
    }
}
