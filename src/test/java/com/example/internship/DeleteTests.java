package com.example.internship;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import com.example.internship.entity.*;
import com.example.internship.repository.*;

// Not @Transactional: the database must really refuse the delete
@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser(roles = "ADMIN")
class DeleteTests {
	@Autowired MockMvc mvc;
	@Autowired StudentRepository students;
	@Autowired CompanyRepository companies;
	@Autowired InternshipRepository internships;

	@Test
	void studentWithAnInternshipIsNotDeleted() throws Exception {
		Student student = new Student();
		student.setFirstName("Test");
		student.setLastName("Student");
		student.setEmail("delete-student@example.com");
		student = students.save(student);

		Company company = new Company();
		company.setName("Test Company");
		company.setEmail("delete-company@example.com");
		company.setAddress("Tunis");
		company = companies.save(company);

		Internship internship = new Internship();
		internship.setStudent(student);
		internship.setCompany(company);
		internship.setStartDate(LocalDate.of(2027, 2, 1));
		internship.setEndDate(LocalDate.of(2027, 5, 31));
		internship = internships.save(internship);

		try {
			mvc.perform(post("/admin/students/" + student.getId() + "/delete").with(csrf()))
					.andExpect(redirectedUrl("/admin/students"))
					.andExpect(flash().attributeExists("error"));
		} finally {
			internships.delete(internship);
			students.delete(student);
			companies.delete(company);
		}
	}
}
