package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.exception.AlreadyAppliedForJobException;
import com.examly.springapp.model.Application;
import com.examly.springapp.repository.ApplicationRepo;

import jakarta.persistence.EntityNotFoundException;

@Service 
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepo appRepo;
    
    public ApplicationServiceImpl(ApplicationRepo appRepo) {
        this.appRepo = appRepo;
    }
    
    public Application saveApplication(Application app) {
        if (appRepo.existsByUserAndJob(app.getUser(), app.getJob())) {
            throw new AlreadyAppliedForJobException("You have already applied for this job");
        }
        return appRepo.save(app);
    }
    
    public List<Application> getAllApplications() {
        return appRepo.findAll();
    }

    public List<Application> getApplicationsByUserId(Long userId) {
        return appRepo.findByUserUserId(userId);
    }

    public Application updateApplicationStatus(int applicationId, String status) {
        Application app = appRepo.findById(applicationId)
            .orElseThrow(() -> new EntityNotFoundException("Application not found"));
        app.setStatus(status);
        return appRepo.save(app);
    }
    
    }
