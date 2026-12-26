package com.example.internship.entity;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;

@Entity
public class Internship {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull
	@ManyToOne(optional = false)
	private Student student;

	@NotNull
	@ManyToOne(optional = false)
	private Company company;

	// Can be empty: the admin may assign the teacher later
	@ManyToOne
	private Teacher teacher;

	@NotNull
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private LocalDate startDate;

	@NotNull
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private LocalDate endDate;

	@NotNull
	@Enumerated(EnumType.STRING)
	private InternshipStatus status = InternshipStatus.PLANNED;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public Student getStudent() { return student; }
	public void setStudent(Student student) { this.student = student; }
	public Company getCompany() { return company; }
	public void setCompany(Company company) { this.company = company; }
	public Teacher getTeacher() { return teacher; }
	public void setTeacher(Teacher teacher) { this.teacher = teacher; }
	public LocalDate getStartDate() { return startDate; }
	public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
	public LocalDate getEndDate() { return endDate; }
	public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
	public InternshipStatus getStatus() { return status; }
	public void setStatus(InternshipStatus status) { this.status = status; }
}