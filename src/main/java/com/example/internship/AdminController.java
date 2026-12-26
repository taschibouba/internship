package com.example.internship;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin")
public class AdminController {
	private final StudentRepository students;
	private final TeacherRepository teachers;
	private final CompanyRepository companies;

	public AdminController(StudentRepository students, TeacherRepository teachers, CompanyRepository companies) {
		this.students = students;
		this.teachers = teachers;
		this.companies = companies;
	}

	@GetMapping("/students")
	public String students(Model model) {
		model.addAttribute("students", students.findAll());
		model.addAttribute("student", new Student());
		return "admin/students";
	}

	@PostMapping("/students")
	public String saveStudent(@Valid Student student, BindingResult result, Model model) {
		if (result.hasErrors()) {
			model.addAttribute("students", students.findAll());
			return "admin/students";
		}
		students.save(student);
		return "redirect:/admin/students";
	}

	@GetMapping("/students/{id}/edit")
	public String editStudent(@PathVariable Long id, Model model) {
		model.addAttribute("student", students.findById(id).orElseThrow());
		model.addAttribute("students", students.findAll());
		return "admin/students";
	}

	@PostMapping("/students/{id}/delete")
	public String deleteStudent(@PathVariable Long id) {
		students.deleteById(id);
		return "redirect:/admin/students";
	}

	@GetMapping("/teachers")
	public String teachers(Model model) {
		model.addAttribute("teachers", teachers.findAll());
		model.addAttribute("teacher", new Teacher());
		return "admin/teachers";
	}

	@PostMapping("/teachers")
	public String saveTeacher(@Valid Teacher teacher, BindingResult result, Model model) {
		if (result.hasErrors()) {
			model.addAttribute("teachers", teachers.findAll());
			return "admin/teachers";
		}
		this.teachers.save(teacher);
		return "redirect:/admin/teachers";
	}

	@GetMapping("/teachers/{id}/edit")
	public String editTeacher(@PathVariable Long id, Model model) {
		model.addAttribute("teacher", teachers.findById(id).orElseThrow());
		model.addAttribute("teachers", teachers.findAll());
		return "admin/teachers";
	}

	@PostMapping("/teachers/{id}/delete")
	public String deleteTeacher(@PathVariable Long id) {
		teachers.deleteById(id);
		return "redirect:/admin/teachers";
	}

	@GetMapping("/companies")
	public String companies(Model model) {
		model.addAttribute("companies", companies.findAll());
		model.addAttribute("company", new Company());
		return "admin/companies";
	}

	@PostMapping("/companies")
	public String saveCompany(@Valid Company company, BindingResult result, Model model) {
		if (result.hasErrors()) {
			model.addAttribute("companies", companies.findAll());
			return "admin/companies";
		}
		this.companies.save(company);
		return "redirect:/admin/companies";
	}

	@GetMapping("/companies/{id}/edit")
	public String editCompany(@PathVariable Long id, Model model) {
		model.addAttribute("company", companies.findById(id).orElseThrow());
		model.addAttribute("companies", companies.findAll());
		return "admin/companies";
	}

	@PostMapping("/companies/{id}/delete")
	public String deleteCompany(@PathVariable Long id) {
		companies.deleteById(id);
		return "redirect:/admin/companies";
	}
}
