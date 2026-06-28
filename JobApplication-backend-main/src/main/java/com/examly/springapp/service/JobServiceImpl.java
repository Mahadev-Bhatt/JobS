package com.examly.springapp.service;

import org.springframework.stereotype.Service; 
import java.util.*; 
import com.examly.springapp.model.*; 
import com.examly.springapp.repository.*; 


@Service
 public class JobServiceImpl implements JobService {

        private JobRepository jobRepo;

        public JobServiceImpl(JobRepository jobRepo) {
         this.jobRepo = jobRepo;
}

public Job createJob(Job job) { 
    return jobRepo.save(job); 
}

public Job updateJob(int id, Job job) {
    Job existing = jobRepo.findById(id).orElseThrow();
    existing.setTitle(job.getTitle());
    existing.setDescription(job.getDescription());
    existing.setLocation(job.getLocation());
    existing.setCompany(job.getCompany());
    return jobRepo.save(existing);
}

public Optional<Job> getJobById(int id) { 
    return jobRepo.findById(id); 
}
public List<Job> getAllJobs() { 
    return jobRepo.findAll();
 }
public void deleteJob(int id) { 
    jobRepo.deleteById(id); 
}

}