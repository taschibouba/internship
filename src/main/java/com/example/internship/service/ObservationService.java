package com.example.internship.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.internship.entity.Observation;
import com.example.internship.exception.NotFoundException;
import com.example.internship.repository.ObservationRepository;

@Service
public class ObservationService {
	private final ObservationRepository repository;

	public ObservationService(ObservationRepository repository) {
		this.repository = repository;
	}

	public List<Observation> findByInternship(Long internshipId) {
		return repository.findByInternshipIdOrderByDateDesc(internshipId);
	}

	public Observation findById(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new NotFoundException("Observation " + id + " not found"));
	}

	public void save(Observation item) {
		repository.save(item);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
}
