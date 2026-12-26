package com.example.internship.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.internship.entity.Deliverable;
import com.example.internship.exception.NotFoundException;
import com.example.internship.repository.DeliverableRepository;

@Service
public class DeliverableService {
	private final DeliverableRepository repository;

	public DeliverableService(DeliverableRepository repository) {
		this.repository = repository;
	}

	public List<Deliverable> findByInternship(Long internshipId) {
		return repository.findByInternshipIdOrderByDateDesc(internshipId);
	}

	public Deliverable findById(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new NotFoundException("Deliverable " + id + " not found"));
	}

	public void save(Deliverable item) {
		repository.save(item);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
}
