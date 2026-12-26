package com.example.internship.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.internship.entity.ProgressStep;
import com.example.internship.exception.NotFoundException;
import com.example.internship.repository.ProgressStepRepository;

@Service
public class ProgressStepService {
	private final ProgressStepRepository repository;

	public ProgressStepService(ProgressStepRepository repository) {
		this.repository = repository;
	}

	public List<ProgressStep> findByInternship(Long internshipId) {
		return repository.findByInternshipIdOrderByDateDesc(internshipId);
	}

	public ProgressStep findById(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new NotFoundException("ProgressStep " + id + " not found"));
	}

	// Used by the student: a new step is never validated
	public void declare(ProgressStep item) {
		item.setId(null);
		item.setValidated(false);
		repository.save(item);
	}

	// Used by the teacher
	public void validate(Long id) {
		ProgressStep step = findById(id);
		step.setValidated(true);
		repository.save(step);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
}
