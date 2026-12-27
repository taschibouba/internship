package com.example.internship.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentSpaceController {

    @GetMapping("/student")
    public String space() {
        return "student/space";
    }
}