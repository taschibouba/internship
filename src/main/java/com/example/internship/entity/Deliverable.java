package com.example.internship.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import org.hibernate.validator.constraints.URL;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
public class Deliverable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull
	@ManyToOne(optional = false)
	private Internship internship;

	@NotBlank
	private String title;

	@NotBlank
	@URL
	@Column(length = 500)
	private String url;

	@NotNull
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private LocalDate date = LocalDate.now();

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public Internship getInternship() { return internship; }
	public void setInternship(Internship internship) { this.internship = internship; }
	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	public String getUrl() { return url; }
	public void setUrl(String url) { this.url = url; }
	public LocalDate getDate() { return date; }
	public void setDate(LocalDate date) { this.date = date; }
}
