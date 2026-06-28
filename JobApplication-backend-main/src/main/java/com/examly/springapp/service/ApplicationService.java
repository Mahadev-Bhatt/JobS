package com.examly.springapp.service;

import java.util.*; 
import com.examly.springapp.model.Application;

public interface ApplicationService { 
    Application saveApplication(Application app); 
    List<Application> getAllApplications();
    List<Application> getApplicationsByUserId(Long userId);
    Application updateApplicationStatus(int applicationId, String status);
}

