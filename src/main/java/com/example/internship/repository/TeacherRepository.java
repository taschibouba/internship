package com.example.internship.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.internship.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
	Optional<Teacher> findByEmail(String email);

	boolean existsByEmail(String email);

	boolean existsByEmailAndIdNot(String email, Long id);
}
