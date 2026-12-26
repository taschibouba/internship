package com.example.internship.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.internship.entity.Meeting;
import com.example.internship.exception.NotFoundException;
import com.example.internship.repository.MeetingRepository;

@Service
public class MeetingService {
	private final MeetingRepository repository;

	public MeetingService(MeetingRepository repository) {
		this.repository = repository;
	}

	public List<Meeting> findByInternship(Long internshipId) {
		return repository.findByInternshipIdOrderByDateTimeAsc(internshipId);
	}

	public Meeting findById(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new NotFoundException("Meeting " + id + " not found"));
	}

	public void save(Meeting item) {
		repository.save(item);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
}
