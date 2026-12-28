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

import com.example.internship.entity.Company;
import com.example.internship.service.CompanyService;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin/companies")
public class CompanyController {
	private final CompanyService service;

	public CompanyController(CompanyService service) {
		this.service = service;
	}

	@GetMapping
	public String list(Model model) {
		model.addAttribute("company", new Company());
		return page(model);
	}

	@GetMapping("/{id}/edit")
	public String edit(@PathVariable Long id, Model model) {
		model.addAttribute("company", service.findById(id));
		return page(model);
	}

	@PostMapping
	public String save(@Valid Company company, BindingResult result, Model model) {
		if (!result.hasFieldErrors("email") && service.emailTaken(company)) {
			result.rejectValue("email", "duplicate", "This email is already used");
		}
		if (result.hasErrors()) {
			return page(model);
		}
		service.save(company);
		return "redirect:/admin/companies";
	}

	@PostMapping("/{id}/delete")
	public String delete(@PathVariable Long id, RedirectAttributes redirect) {
		try {
			service.delete(id);
		} catch (DataIntegrityViolationException e) {
			redirect.addFlashAttribute("error", "This company has an internship and cannot be deleted");
		}
		return "redirect:/admin/companies";
	}

	private String page(Model model) {
		model.addAttribute("companies", service.findAll());
		return "admin/companies";
	}
}
