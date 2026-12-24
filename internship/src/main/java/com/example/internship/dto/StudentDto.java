package com.example.internship.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class StudentDto {
    @NotBlank private String name;
    @NotBlank @Email private String email;
}