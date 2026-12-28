package com.example.internship.web;

import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.internship.entity.*;
import com.example.internship.exception.NotFoundException;
import com.example.internship.security.AppUser;
import com.example.internship.service.*;

@Controller
@RequestMapping("/teacher")
public class TeacherSpaceController {
	private static final String PAGE = "/teacher/{teacherId}/internships/{id}";

	private final TeacherService teachers;
	private final InternshipService internships;
	private final MeetingService meetings;
	private final ObservationService observations;
	private final ProgressStepService steps;
	private final DeliverableService deliverables;

	public TeacherSpaceController(TeacherService teachers, InternshipService internships,
			MeetingService meetings, ObservationService observations, ProgressStepService steps,
			DeliverableService deliverables) {
		this.teachers = teachers;
		this.internships = internships;
		this.meetings = meetings;
		this.observations = observations;
		this.steps = steps;
		this.deliverables = deliverables;
	}

	@GetMapping
	public String home(@AuthenticationPrincipal AppUser user) {
		return "redirect:/teacher/" + user.getId();
	}

	@GetMapping("/{teacherId}")
	public String myStudents(@PathVariable Long teacherId, Model model) {
		model.addAttribute("teacher", teachers.findById(teacherId));
		model.addAttribute("internships", internships.findByTeacher(teacherId));
		return "teacher/students";
	}

	@GetMapping("/{teacherId}/internships/{id}")
	public String followUp(@PathVariable Long teacherId, @PathVariable Long id, Model model) {
		model.addAttribute("teacherId", teacherId);
		model.addAttribute("internship", own(teacherId, id));
		model.addAttribute("meetings", meetings.findByInternship(id));
		model.addAttribute("observations", observations.findByInternship(id));
		model.addAttribute("steps", steps.findByInternship(id));
		model.addAttribute("deliverables", deliverables.findByInternship(id));
		return "teacher/follow-up";
	}

	@PostMapping("/{teacherId}/internships/{id}/meetings")
	public String addMeeting(@PathVariable Long teacherId, @PathVariable Long id,
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateTime,
			@RequestParam String subject) {
		Internship internship = own(teacherId, id);
		if (!subject.isBlank()) {
			Meeting meeting = new Meeting();
			meeting.setInternship(internship);
			meeting.setDateTime(dateTime);
			meeting.setSubject(subject);
			meetings.save(meeting);
		}
		return "redirect:" + PAGE;
	}

	@PostMapping("/{teacherId}/internships/{id}/meetings/{meetingId}/delete")
	public String deleteMeeting(@PathVariable Long teacherId, @PathVariable Long id, @PathVariable Long meetingId) {
		own(teacherId, id);
		check(meetings.findById(meetingId).getInternship(), id);
		meetings.delete(meetingId);
		return "redirect:" + PAGE;
	}

	@PostMapping("/{teacherId}/internships/{id}/observations")
	public String addObservation(@PathVariable Long teacherId, @PathVariable Long id,
			@RequestParam String text, @RequestParam(defaultValue = "") String recommendation) {
		Internship internship = own(teacherId, id);
		if (!text.isBlank()) {
			Observation observation = new Observation();
			observation.setInternship(internship);
			observation.setText(text);
			observation.setRecommendation(recommendation);
			observations.save(observation);
		}
		return "redirect:" + PAGE;
	}

	@PostMapping("/{teacherId}/internships/{id}/steps/{stepId}/validate")
	public String validate(@PathVariable Long teacherId, @PathVariable Long id, @PathVariable Long stepId) {
		own(teacherId, id);
		check(steps.findById(stepId).getInternship(), id);
		steps.validate(stepId);
		return "redirect:" + PAGE;
	}

	// A teacher only reaches the internships assigned to them
	private Internship own(Long teacherId, Long id) {
		Internship internship = internships.findById(id);
		if (internship.getTeacher() == null || !internship.getTeacher().getId().equals(teacherId)) {
			throw new NotFoundException("Internship " + id + " not found");
		}
		return internship;
	}

	private void check(Internship internship, Long id) {
		if (!internship.getId().equals(id)) {
			throw new NotFoundException("Not found");
		}
	}
}
