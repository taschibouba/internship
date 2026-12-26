package com.example.internship.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.internship.entity.Teacher;
import com.example.internship.exception.NotFoundException;
import com.example.internship.repository.TeacherRepository;

@Service
public class TeacherService {
	private final TeacherRepository repository;

	public TeacherService(TeacherRepository repository) {
		this.repository = repository;
	}

	public List<Teacher> findAll() {
		return repository.findAll();
	}

	public Teacher findById(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new NotFoundException("Teacher " + id + " not found"));
	}

	public boolean emailTaken(Teacher item) {
		return item.getId() == null
				? repository.existsByEmail(item.getEmail())
				: repository.existsByEmailAndIdNot(item.getEmail(), item.getId());
	}

	public void save(Teacher item) {
		repository.save(item);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
}
