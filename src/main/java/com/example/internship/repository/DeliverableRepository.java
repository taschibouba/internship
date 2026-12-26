package com.example.internship.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.internship.entity.Deliverable;

public interface DeliverableRepository extends JpaRepository<Deliverable, Long> {
	List<Deliverable> findByInternshipIdOrderByDateDesc(Long internshipId);
}
