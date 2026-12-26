package com.example.internship.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.internship.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {
	boolean existsByEmail(String email);

	boolean existsByEmailAndIdNot(String email, Long id);
}
