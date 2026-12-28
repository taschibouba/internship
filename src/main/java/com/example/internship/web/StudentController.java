package com.example.internship.web;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.internship.entity.Student;
import com.example.internship.service.StudentService;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin/students")
public class StudentController {
	private final StudentService service;

	public StudentController(StudentService service) {
		this.service = service;
	}

	@GetMapping
	public String list(Model model) {
		model.addAttribute("student", new Student());
		return page(model);
	}

	@GetMapping("/{id}/edit")
	public String edit(@PathVariable Long id, Model model) {
		model.addAttribute("student", service.findById(id));
		return page(model);
	}

	@PostMapping
	public String save(@Valid Student student, BindingResult result,
			@RequestParam(defaultValue = "") String password, Model model) {
		if (!result.hasFieldErrors("email") && service.emailTaken(student)) {
			result.rejectValue("email", "duplicate", "This email is already used");
		}
		boolean badPassword = !password.isBlank() && (password.length() < 8 || password.length() > 64);
		if (badPassword) {
			model.addAttribute("passwordError", "Use 8 to 64 characters");
		}
		if (result.hasErrors() || badPassword) {
			return page(model);
		}
		service.save(student, password);
		return "redirect:/admin/students";
	}

	@PostMapping("/{id}/delete")
	public String delete(@PathVariable Long id, RedirectAttributes redirect) {
		try {
			service.delete(id);
		} catch (DataIntegrityViolationException e) {
			redirect.addFlashAttribute("error", "This student has an internship and cannot be deleted");
		}
		return "redirect:/admin/students";
	}

	private String page(Model model) {
		model.addAttribute("students", service.findAll());
		return "admin/students";
	}
}
