package com.example.internship.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.internship.entity.Internship;
import com.example.internship.entity.InternshipStatus;
import com.example.internship.exception.NotFoundException;
import com.example.internship.repository.InternshipRepository;

@Service
public class InternshipService {
	private final InternshipRepository repository;

	public InternshipService(InternshipRepository repository) {
		this.repository = repository;
	}

	public List<Internship> findAll() {
		return repository.findAll();
	}

	public Internship findById(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new NotFoundException("Internship " + id + " not found"));
	}

	public List<Internship> findByStudent(Long studentId) {
		return repository.findByStudentId(studentId);
	}

	public List<Internship> findByTeacher(Long teacherId) {
		return repository.findByTeacherId(teacherId);
	}

	public long countByStatus(InternshipStatus status) {
		return repository.countByStatus(status);
	}

	public boolean datesValid(Internship item) {
		return item.getStartDate() != null
				&& item.getEndDate() != null
				&& item.getEndDate().isAfter(item.getStartDate());
	}

	public void save(Internship item) {
		if (!datesValid(item)) {
			throw new IllegalArgumentException("End date must be after start date");
		}
		repository.save(item);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
}