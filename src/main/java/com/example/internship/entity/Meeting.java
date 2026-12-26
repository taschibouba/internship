package com.example.internship.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
public class Meeting {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull
	@ManyToOne(optional = false)
	private Internship internship;

	@NotNull
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
	private LocalDateTime dateTime;

	@NotBlank
	private String subject;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public Internship getInternship() { return internship; }
	public void setInternship(Internship internship) { this.internship = internship; }
	public LocalDateTime getDateTime() { return dateTime; }
	public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }
	public String getSubject() { return subject; }
	public void setSubject(String subject) { this.subject = subject; }
}
