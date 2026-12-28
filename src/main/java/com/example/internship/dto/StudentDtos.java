package com.example.internship.dto;

import java.time.LocalDate;

import org.hibernate.validator.constraints.URL;

import com.example.internship.entity.*;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public final class StudentDtos {

    public record InternshipDto(Long id, String company, String teacher,
            LocalDate startDate, LocalDate endDate, InternshipStatus status) {
        public static InternshipDto of(Internship i) {
            String teacher = i.getTeacher() == null ? null
                    : i.getTeacher().getFirstName() + " " + i.getTeacher().getLastName();
            return new InternshipDto(i.getId(), i.getCompany().getName(), teacher,
                    i.getStartDate(), i.getEndDate(), i.getStatus());
        }
    }

    public record NewStep(@NotBlank @Size(max = 255) String title,
            @Size(max = 2000) String description) {}

    public record StepDto(Long id, LocalDate date, String title,
            String description, boolean validated) {
        public static StepDto of(ProgressStep s) {
            return new StepDto(s.getId(), s.getDate(), s.getTitle(),
                    s.getDescription(), s.isValidated());
        }
    }

    public record NewDeliverable(@NotBlank @Size(max = 255) String title,
            @NotBlank @URL @Size(max = 500) String url) {}

    public record DeliverableDto(Long id, LocalDate date, String title, String url) {
        public static DeliverableDto of(Deliverable d) {
            return new DeliverableDto(d.getId(), d.getDate(), d.getTitle(), d.getUrl());
        }
    }

    public record ObservationDto(LocalDate date, String text, String recommendation) {
        public static ObservationDto of(Observation o) {
            return new ObservationDto(o.getDate(), o.getText(), o.getRecommendation());
        }
    }
}