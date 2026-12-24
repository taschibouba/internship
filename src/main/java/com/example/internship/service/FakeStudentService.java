package com.example.internship.service;

import com.example.internship.dto.StudentDto;
import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class FakeStudentService implements StudentService {
    private final List<StudentDto> students = new ArrayList<>();
    public List<StudentDto> findAll() { return students; }
    public void create(StudentDto s) { students.add(s); }
}