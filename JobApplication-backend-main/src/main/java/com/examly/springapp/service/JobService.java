package com.examly.springapp.service;

import java.util.*;

import com.examly.springapp.model.Job; 

public interface JobService { 
    Job createJob(Job job);
     Job updateJob(int id, Job job); 
     Optional<Job> getJobById(int id); 
     List<Job> getAllJobs(); 
     void deleteJob(int id); }
