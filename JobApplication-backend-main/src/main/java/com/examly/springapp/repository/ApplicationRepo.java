package com.examly.springapp.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
 import com.examly.springapp.model.*;



public interface ApplicationRepo extends JpaRepository<Application, Integer> {
    boolean existsByUserAndJob(User user, Job job);
    List<Application> findByUserUserId(Long userId);
}



