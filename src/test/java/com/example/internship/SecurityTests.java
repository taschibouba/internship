package com.example.internship;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityTests {
	@Autowired MockMvc mvc;

	@Test
	void visitorIsSentToLogin() throws Exception {
		mvc.perform(get("/admin/students").accept("text/html")).andExpect(status().is3xxRedirection());
	}

	@Test
	@WithMockUser(roles = "STUDENT")
	void studentCannotOpenAdminPages() throws Exception {
		mvc.perform(get("/admin/students")).andExpect(status().isForbidden());
	}

	@Test
	@WithMockUser(roles = "ADMIN")
	void adminOpensAdminPages() throws Exception {
		mvc.perform(get("/admin/students")).andExpect(status().isOk());
		mvc.perform(get("/admin/teachers")).andExpect(status().isOk());
	}
}
