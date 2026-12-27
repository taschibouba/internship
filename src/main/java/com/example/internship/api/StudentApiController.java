package com.example.internship.api;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import com.example.internship.dto.StudentDtos.*;
import com.example.internship.entity.*;
import com.example.internship.exception.NotFoundException;
import com.example.internship.security.AppUser;
import com.example.internship.service.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/student/internships")
public class StudentApiController {

    private final InternshipService internships;
    private final ProgressStepService steps;
    private final DeliverableService deliverables;
    private final ObservationService observations;

    public StudentApiController(InternshipService internships, ProgressStepService steps,
            DeliverableService deliverables, ObservationService observations) {
        this.internships = internships;
        this.steps = steps;
        this.deliverables = deliverables;
        this.observations = observations;
    }

    @GetMapping
    public List<InternshipDto> mine(@AuthenticationPrincipal AppUser user) {
        return internships.findByStudent(user.getId()).stream().map(InternshipDto::of).toList();
    }

    @GetMapping("/{id}/steps")
    public List<StepDto> steps(@AuthenticationPrincipal AppUser user, @PathVariable Long id) {
        own(user, id);
        return steps.findByInternship(id).stream().map(StepDto::of).toList();
    }

    @PostMapping("/{id}/steps")
    @ResponseStatus(HttpStatus.CREATED)
    public StepDto declare(@AuthenticationPrincipal AppUser user, @PathVariable Long id,
            @Valid @RequestBody NewStep body) {
        ProgressStep step = new ProgressStep();
        step.setInternship(own(user, id));
        step.setTitle(body.title());
        step.setDescription(body.description());
        steps.declare(step);
        return StepDto.of(step);
    }

    @GetMapping("/{id}/deliverables")
    public List<DeliverableDto> deliverables(@AuthenticationPrincipal AppUser user, @PathVariable Long id) {
        own(user, id);
        return deliverables.findByInternship(id).stream().map(DeliverableDto::of).toList();
    }

    @PostMapping("/{id}/deliverables")
    @ResponseStatus(HttpStatus.CREATED)
    public DeliverableDto submit(@AuthenticationPrincipal AppUser user, @PathVariable Long id,
            @Valid @RequestBody NewDeliverable body) {
        Deliverable item = new Deliverable();
        item.setInternship(own(user, id));
        item.setTitle(body.title());
        item.setUrl(body.url());
        deliverables.save(item);
        return DeliverableDto.of(item);
    }

    @GetMapping("/{id}/observations")
    public List<ObservationDto> observations(@AuthenticationPrincipal AppUser user, @PathVariable Long id) {
        own(user, id);
        return observations.findByInternship(id).stream().map(ObservationDto::of).toList();
    }

    // A student can only access their own internship
    private Internship own(AppUser user, Long id) {
        Internship internship = internships.findById(id);
        if (!internship.getStudent().getId().equals(user.getId())) {
            throw new NotFoundException("Internship " + id + " not found");
        }
        return internship;
    }
}