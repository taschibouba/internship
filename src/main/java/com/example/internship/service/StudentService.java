package com.example.internship.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.internship.entity.Student;
import com.example.internship.exception.NotFoundException;
import com.example.internship.repository.StudentRepository;

@Service
public class StudentService {
	private final StudentRepository repository;

	public StudentService(StudentRepository repository) {
		this.repository = repository;
	}

	public List<Student> findAll() {
		return repository.findAll();
	}

	public Student findById(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new NotFoundException("Student " + id + " not found"));
	}

	public boolean emailTaken(Student item) {
		return item.getId() == null
				? repository.existsByEmail(item.getEmail())
				: repository.existsByEmailAndIdNot(item.getEmail(), item.getId());
	}

	public void save(Student item) {
		repository.save(item);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
}
