package com.example.internship;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import com.example.internship.security.AppUser;

@SpringBootTest
@AutoConfigureMockMvc
class StudentApiTests {

    @Autowired
    MockMvc mvc;

    private final AppUser student = new AppUser(999L, "s@example.com", "unused", "STUDENT");

    @Test
    void studentListsTheirInternships() throws Exception {
        mvc.perform(get("/api/student/internships").with(user(student)))
                .andExpect(status().isOk());
    }

    @Test
    void unknownInternshipIsNotFound() throws Exception {
        mvc.perform(get("/api/student/internships/999999/steps").with(user(student)))
                .andExpect(status().isNotFound());
    }

    @Test
    void postWithoutCsrfIsRefused() throws Exception {
        mvc.perform(post("/api/student/internships/1/steps").with(user(student)))
                .andExpect(status().isForbidden());
    }

    @Test
    void studentPageOpens() throws Exception {
        mvc.perform(get("/student").with(user(student)))
                .andExpect(status().isOk());
    }
}