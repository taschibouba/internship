package com.example.internship.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.internship.entity.ProgressStep;

public interface ProgressStepRepository extends JpaRepository<ProgressStep, Long> {
	List<ProgressStep> findByInternshipIdOrderByDateDesc(Long internshipId);
}
