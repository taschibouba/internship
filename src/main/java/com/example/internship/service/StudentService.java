package com.example.internship.service;

import com.example.internship.dto.StudentDto;
import java.util.List;

public interface StudentService {
    List<StudentDto> findAll();
    void create(StudentDto student);
}