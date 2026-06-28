package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Job;
import com.examly.springapp.service.JobService;


@RestController
 @RequestMapping("/api/jobs")
  public class JobController {

private final JobService jobService;

public JobController(JobService jobService) {
    this.jobService = jobService;
}

@PostMapping
public ResponseEntity<Job> createJob(@RequestBody Job job) {
    Job j = jobService.createJob(job);
    
    return ResponseEntity.status(201).body(j);
}

@GetMapping
public List<Job> getAllJobs() {
    return jobService.getAllJobs();
}

@GetMapping("/{id}")
public Optional<Job> getJob(@PathVariable int id) {
    return jobService.getJobById(id);
}

@PutMapping("/{id}")
public Job updateJob(@PathVariable int id, @RequestBody Job job) {
    return jobService.updateJob(id, job);
}

@DeleteMapping("/{id}")
public void deleteJob(@PathVariable int id) {
    jobService.deleteJob(id);
}

}
