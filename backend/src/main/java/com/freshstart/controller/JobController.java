package com.freshstart.controller;

import com.freshstart.model.Job;
import com.freshstart.repository.JobRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    private final JobRepository jobs;
    public JobController(JobRepository jobs){this.jobs=jobs;}

    @GetMapping
    public List<Job> getJobs(@RequestParam(required=false) String keyword,
                             @RequestParam(required=false) String location) {
        return jobs.search(blankToNull(keyword), blankToNull(location));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Job createJob(@RequestBody Job job) {
        if (isBlank(job.getTitle()) || isBlank(job.getCompany()) ||
            isBlank(job.getLocation()) || isBlank(job.getType()) || isBlank(job.getDescription())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Required job fields are missing");
        }
        job.setId(null);
        return jobs.save(job);
    }

    private String blankToNull(String s){return isBlank(s)?null:s.trim();}
    private boolean isBlank(String s){return s==null || s.trim().isEmpty();}
}
