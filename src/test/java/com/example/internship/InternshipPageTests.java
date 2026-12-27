package com.example.internship;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import com.example.internship.entity.*;
import com.example.internship.repository.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@WithMockUser(roles = "ADMIN")
class InternshipPageTests {
	@Autowired MockMvc mvc;
	@Autowired StudentRepository students;
	@Autowired CompanyRepository companies;
	@Autowired InternshipRepository internships;

	@Test
	void emptyPagesOpen() throws Exception {
		mvc.perform(get("/admin/internships")).andExpect(status().isOk());
		mvc.perform(get("/admin/internships/new")).andExpect(status().isOk());
	}

	@Test
	void internshipIsCreatedFromTheForm() throws Exception {
		Student student = new Student();
		student.setFirstName("Test");
		student.setLastName("Student");
		student.setEmail("page-student@example.com");
		student = students.save(student);

		Company company = new Company();
		company.setName("Test Company");
		company.setEmail("page-company@example.com");
		company.setAddress("Tunis");
		company = companies.save(company);

		mvc.perform(post("/admin/internships").with(csrf())
				.param("student", student.getId().toString())
				.param("company", company.getId().toString())
				.param("teacher", "")
				.param("startDate", "2027-02-01")
				.param("endDate", "2027-05-31")
				.param("status", "PLANNED"))
				.andExpect(redirectedUrl("/admin/internships"));

		Long id = internships.findByStudentId(student.getId()).get(0).getId();
		mvc.perform(get("/admin/internships")).andExpect(status().isOk());
		mvc.perform(get("/admin/internships/" + id + "/edit")).andExpect(status().isOk());
	}
}
