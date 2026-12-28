package com.example.internship;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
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
import org.springframework.test.web.servlet.request.RequestPostProcessor;

import com.example.internship.entity.*;
import com.example.internship.repository.*;
import com.example.internship.security.AppUser;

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
	@Autowired DeliverableRepository deliverables;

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

	private RequestPostProcessor teacher(Long id) {
		return user(new AppUser(id, "t-teacher@example.com", "unused", "TEACHER"));
	}

	@Test
	void teacherFollowsAnInternship() throws Exception {
		Internship internship = newInternship();
		ProgressStep step = new ProgressStep();
		step.setInternship(internship);
		step.setTitle("Login page");
		steps.save(step);
		Deliverable deliverable = new Deliverable();
		deliverable.setInternship(internship);
		deliverable.setTitle("Report");
		deliverable.setUrl("https://example.com/report");
		deliverables.save(deliverable);
		Long teacherId = internship.getTeacher().getId();
		String page = "/teacher/" + teacherId + "/internships/" + internship.getId();

		mvc.perform(post(page + "/meetings").param("dateTime", "2027-02-10T10:00").param("subject", "Review").with(teacher(teacherId)).with(csrf()))
				.andExpect(status().is3xxRedirection());
		mvc.perform(post(page + "/observations").param("text", "Good start").with(teacher(teacherId)).with(csrf()))
				.andExpect(status().is3xxRedirection());
		mvc.perform(post(page + "/steps/" + step.getId() + "/validate").with(teacher(teacherId)).with(csrf()))
				.andExpect(status().is3xxRedirection());

		assertTrue(steps.findById(step.getId()).orElseThrow().isValidated());
		mvc.perform(get("/teacher").with(teacher(teacherId))).andExpect(status().is3xxRedirection());
		mvc.perform(get("/teacher/" + teacherId).with(teacher(teacherId))).andExpect(status().isOk());
		mvc.perform(get(page).with(teacher(teacherId))).andExpect(status().isOk());
	}

	@Test
	void anotherTeacherCannotOpenIt() throws Exception {
		Internship internship = newInternship();

		Long owner = internship.getTeacher().getId();
		String path = "/teacher/" + owner + "/internships/" + internship.getId();

		mvc.perform(get(path).with(teacher(owner + 1))).andExpect(status().isForbidden());
		// Using their own id does not help either
		mvc.perform(get("/teacher/" + (owner + 1) + "/internships/" + internship.getId())
				.with(teacher(owner + 1))).andExpect(status().isNotFound());
	}
}
