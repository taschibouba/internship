package com.example.internship.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.internship.entity.Student;
import com.example.internship.exception.NotFoundException;
import com.example.internship.repository.StudentRepository;

@Service
public class StudentService {
	private final StudentRepository repository;
	private final PasswordEncoder encoder;

	public StudentService(StudentRepository repository, PasswordEncoder encoder) {
		this.repository = repository;
		this.encoder = encoder;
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

	// A blank password keeps the current one
	public void save(Student item, String password) {
		if (password.isBlank()) {
			item.setPasswordHash(item.getId() == null ? null : findById(item.getId()).getPasswordHash());
		} else {
			item.setPasswordHash(encoder.encode(password));
		}
		repository.save(item);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
}
