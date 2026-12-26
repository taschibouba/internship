package com.example.internship.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.internship.entity.Observation;

public interface ObservationRepository extends JpaRepository<Observation, Long> {
	List<Observation> findByInternshipIdOrderByDateDesc(Long internshipId);
}
