package com.example.internship.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.internship.entity.Internship;
import com.example.internship.entity.InternshipStatus;

public interface InternshipRepository extends JpaRepository<Internship, Long> {
	List<Internship> findByStudentId(Long studentId);

	List<Internship> findByTeacherId(Long teacherId);

	long countByStatus(InternshipStatus status);
}