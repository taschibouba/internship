package com.example.internship.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.internship.entity.Internship;
import com.example.internship.entity.InternshipStatus;
import com.example.internship.service.CompanyService;
import com.example.internship.service.InternshipService;
import com.example.internship.service.StudentService;
import com.example.internship.service.TeacherService;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin/internships")
public class InternshipController {
	private final InternshipService service;
	private final StudentService students;
	private final TeacherService teachers;
	private final CompanyService companies;

	public InternshipController(InternshipService service, StudentService students,
			TeacherService teachers, CompanyService companies) {
		this.service = service;
		this.students = students;
		this.teachers = teachers;
		this.companies = companies;
	}

	@GetMapping
	public String list(Model model) {
		model.addAttribute("internships", service.findAll());
		model.addAttribute("planned", service.countByStatus(InternshipStatus.PLANNED));
		model.addAttribute("inProgress", service.countByStatus(InternshipStatus.IN_PROGRESS));
		model.addAttribute("completed", service.countByStatus(InternshipStatus.COMPLETED));
		return "admin/internships";
	}

	@GetMapping("/new")
	public String create(Model model) {
		model.addAttribute("internship", new Internship());
		return form(model);
	}

	@GetMapping("/{id}/edit")
	public String edit(@PathVariable Long id, Model model) {
		model.addAttribute("internship", service.findById(id));
		return form(model);
	}

	@PostMapping
	public String save(@Valid Internship internship, BindingResult result, Model model) {
		if (internship.getStartDate() != null && internship.getEndDate() != null
				&& !service.datesValid(internship)) {
			result.rejectValue("endDate", "dates", "End date must be after start date");
		}
		if (result.hasErrors()) {
			return form(model);
		}
		service.save(internship);
		return "redirect:/admin/internships";
	}

	private String form(Model model) {
		model.addAttribute("students", students.findAll());
		model.addAttribute("teachers", teachers.findAll());
		model.addAttribute("companies", companies.findAll());
		model.addAttribute("statuses", InternshipStatus.values());
		return "admin/internship-form";
	}
}
