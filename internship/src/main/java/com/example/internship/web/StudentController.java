package com.example.internship.web;

import com.example.internship.dto.StudentDto;
import com.example.internship.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) { this.service = service; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("students", service.findAll());
        return "students/list";
    }

    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("student", new StudentDto());
        return "students/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("student") StudentDto student,
                         BindingResult result) {
        if (result.hasErrors()) return "students/form";
        service.create(student);
        return "redirect:/admin/students";
    }
}