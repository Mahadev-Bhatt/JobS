package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Job;

@RestController
public class TestController {
    @GetMapping("/api/test/welcome")
    public String welcome(){
        return "Welcome to Job Application Project";
    }

    @GetMapping("/api/test/job")
    public List<Job> getJobs(){
        List<Job> list = new ArrayList<>();
        list.add(new Job(1,"Developer","Backend Dev", "TCS","Bhubaneswar"));
        return list;
    }
}


