package com.example.internship.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.internship.entity.Meeting;

public interface MeetingRepository extends JpaRepository<Meeting, Long> {
	List<Meeting> findByInternshipIdOrderByDateTimeAsc(Long internshipId);
}
