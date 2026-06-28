package com.examly.springapp.service;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

@Service 
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;
    
    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }
    
    public User registerUser(User user) { 
        return userRepo.save(user);
    }
    
    public User loginUser(User user) {
        return userRepo.findByEmailAndPassword(user.getEmail(), user.getPassword()).orElse(null);
    }
}