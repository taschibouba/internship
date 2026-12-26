package com.example.internship.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.internship.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
	boolean existsByEmail(String email);

	boolean existsByEmailAndIdNot(String email, Long id);
}
