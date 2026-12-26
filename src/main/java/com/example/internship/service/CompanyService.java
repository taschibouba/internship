package com.example.internship.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.internship.entity.Company;
import com.example.internship.exception.NotFoundException;
import com.example.internship.repository.CompanyRepository;

@Service
public class CompanyService {
	private final CompanyRepository repository;

	public CompanyService(CompanyRepository repository) {
		this.repository = repository;
	}

	public List<Company> findAll() {
		return repository.findAll();
	}

	public Company findById(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new NotFoundException("Company " + id + " not found"));
	}

	public boolean emailTaken(Company item) {
		return item.getId() == null
				? repository.existsByEmail(item.getEmail())
				: repository.existsByEmailAndIdNot(item.getEmail(), item.getId());
	}

	public void save(Company item) {
		repository.save(item);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
}
