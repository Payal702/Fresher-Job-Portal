package com.freshstart.controller;

import com.freshstart.model.JobApplication;
import com.freshstart.repository.ApplicationRepository;
import com.freshstart.repository.JobRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
    private final ApplicationRepository applications;
    private final JobRepository jobs;
    public ApplicationController(ApplicationRepository applications, JobRepository jobs) {
        this.applications=applications; this.jobs=jobs;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobApplication apply(@RequestBody JobApplication application) {
        if (application.getJobId()==null || !jobs.existsById(application.getJobId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Job not found");
        }
        if (blank(application.getCandidateName()) || blank(application.getEmail())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name and email are required");
        }
        application.setId(null);
        return applications.save(application);
    }
    private boolean blank(String value){return value==null || value.trim().isEmpty();}
}
