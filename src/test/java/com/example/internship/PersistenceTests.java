package com.example.internship;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

import com.example.internship.entity.*;
import com.example.internship.repository.*;
import com.example.internship.service.*;

@DataJpaTest
@Import({ InternshipService.class, ProgressStepService.class })
class PersistenceTests {
	@Autowired StudentRepository students;
	@Autowired TeacherRepository teachers;
	@Autowired CompanyRepository companies;
	@Autowired InternshipService internships;
	@Autowired ProgressStepService steps;

	private Internship newInternship() {
		Student student = new Student();
		student.setFirstName("Test");
		student.setLastName("Student");
		student.setEmail("student@example.com");

		Company company = new Company();
		company.setName("Test Company");
		company.setEmail("company@example.com");
		company.setAddress("Tunis");

		Internship internship = new Internship();
		internship.setStudent(students.save(student));
		internship.setCompany(companies.save(company));
		internship.setStartDate(LocalDate.of(2027, 2, 1));
		internship.setEndDate(LocalDate.of(2027, 5, 31));
		internships.save(internship);
		return internship;
	}

	@Test
	void internshipIsSavedAndFoundByStudent() {
		Internship saved = newInternship();

		assertEquals(1, internships.findByStudent(saved.getStudent().getId()).size());
		assertEquals(1, internships.countByStatus(InternshipStatus.PLANNED));
	}

	@Test
	void assignedTeacherSeesTheInternship() {
		Teacher teacher = new Teacher();
		teacher.setFirstName("Test");
		teacher.setLastName("Teacher");
		teacher.setEmail("teacher@example.com");
		teacher = teachers.save(teacher);

		Internship internship = newInternship();
		internship.setTeacher(teacher);
		internships.save(internship);

		assertEquals(1, internships.findByTeacher(teacher.getId()).size());
	}

	@Test
	void wrongDatesAreRefused() {
		Internship internship = newInternship();
		internship.setEndDate(LocalDate.of(2027, 1, 1));

		assertThrows(IllegalArgumentException.class, () -> internships.save(internship));
	}

	@Test
	void stepIsDeclaredThenValidated() {
		Internship internship = newInternship();
		ProgressStep step = new ProgressStep();
		step.setInternship(internship);
		step.setTitle("Login page");
		step.setValidated(true);

		steps.declare(step);
		assertFalse(steps.findById(step.getId()).isValidated());

		steps.validate(step.getId());
		assertTrue(steps.findById(step.getId()).isValidated());
	}
}
