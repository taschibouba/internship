package com.example.internship;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import com.example.internship.entity.*;
import com.example.internship.repository.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class TeacherPageTests {
	@Autowired MockMvc mvc;
	@Autowired StudentRepository students;
	@Autowired TeacherRepository teachers;
	@Autowired CompanyRepository companies;
	@Autowired InternshipRepository internships;
	@Autowired ProgressStepRepository steps;

	private Internship newInternship() {
		Student student = new Student();
		student.setFirstName("Test");
		student.setLastName("Student");
		student.setEmail("t-student@example.com");

		Teacher teacher = new Teacher();
		teacher.setFirstName("Test");
		teacher.setLastName("Teacher");
		teacher.setEmail("t-teacher@example.com");

		Company company = new Company();
		company.setName("Test Company");
		company.setEmail("t-company@example.com");
		company.setAddress("Tunis");

		Internship internship = new Internship();
		internship.setStudent(students.save(student));
		internship.setTeacher(teachers.save(teacher));
		internship.setCompany(companies.save(company));
		internship.setStartDate(LocalDate.of(2027, 2, 1));
		internship.setEndDate(LocalDate.of(2027, 5, 31));
		return internships.save(internship);
	}

	@Test
	void teacherFollowsAnInternship() throws Exception {
		Internship internship = newInternship();
		ProgressStep step = new ProgressStep();
		step.setInternship(internship);
		step.setTitle("Login page");
		steps.save(step);
		Long teacherId = internship.getTeacher().getId();
		String page = "/teacher/" + teacherId + "/internships/" + internship.getId();

		mvc.perform(post(page + "/meetings").param("dateTime", "2027-02-10T10:00").param("subject", "Review"))
				.andExpect(status().is3xxRedirection());
		mvc.perform(post(page + "/observations").param("text", "Good start"))
				.andExpect(status().is3xxRedirection());
		mvc.perform(post(page + "/steps/" + step.getId() + "/validate"))
				.andExpect(status().is3xxRedirection());

		assertTrue(steps.findById(step.getId()).orElseThrow().isValidated());
		mvc.perform(get("/teacher")).andExpect(status().isOk());
		mvc.perform(get("/teacher/" + teacherId)).andExpect(status().isOk());
		mvc.perform(get(page)).andExpect(status().isOk());
	}

	@Test
	void anotherTeacherCannotOpenIt() throws Exception {
		Internship internship = newInternship();

		mvc.perform(get("/teacher/999999/internships/" + internship.getId()))
				.andExpect(status().isNotFound());
	}
}
