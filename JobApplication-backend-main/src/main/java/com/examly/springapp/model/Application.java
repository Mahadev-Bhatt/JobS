package com.examly.springapp.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity 
public class Application {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int applicationId;

private String status;
private int yearsOfExperience;
private String skills;

@Temporal(TemporalType.DATE)
private Date applicationDate;

private String locationPreference;

@ManyToOne
@JoinColumn(name = "job_id", nullable = false)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
private Job job;

@ManyToOne
@JoinColumn(name = "user_id")
@JsonIgnoreProperties({"password", "hibernateLazyInitializer", "handler"})
private User user;



}