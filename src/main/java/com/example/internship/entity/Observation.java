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
import org.springframework.format.annotation.DateTimeFormat;

@Entity
public class Observation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull
	@ManyToOne(optional = false)
	private Internship internship;

	@NotBlank
	@Column(length = 2000)
	private String text;

	@Column(length = 2000)
	private String recommendation;

	@NotNull
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private LocalDate date = LocalDate.now();

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public Internship getInternship() { return internship; }
	public void setInternship(Internship internship) { this.internship = internship; }
	public String getText() { return text; }
	public void setText(String text) { this.text = text; }
	public String getRecommendation() { return recommendation; }
	public void setRecommendation(String recommendation) { this.recommendation = recommendation; }
	public LocalDate getDate() { return date; }
	public void setDate(LocalDate date) { this.date = date; }
}
