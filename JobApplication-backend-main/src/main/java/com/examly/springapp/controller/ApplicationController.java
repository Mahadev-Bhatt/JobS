package com.examly.springapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Application;
import com.examly.springapp.service.ApplicationService;

@RestController
 @RequestMapping("/api/applications") 
 public class ApplicationController {

private final ApplicationService appService;

public ApplicationController(ApplicationService appService) {
    this.appService = appService;
}

@PostMapping
public Application createApp(@RequestBody Application app) {
    return appService.saveApplication(app);
}

@GetMapping
public List<Application> getAll() {
    return appService.getAllApplications();
}

@GetMapping("/user/{userId}")
public List<Application> getByUser(@PathVariable Long userId) {
    return appService.getApplicationsByUserId(userId);
}

@PutMapping("/{applicationId}/status")
public Application updateStatus(@PathVariable int applicationId, @RequestParam String status) {
    return appService.updateApplicationStatus(applicationId, status);
}

}

