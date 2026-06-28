package com.examly.springapp.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController 
@RequestMapping("/api/user") 
public class AuthController {

    private final UserService userService;
    
    public AuthController(UserService userService) {
        this.userService = userService;
    }
    
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        User saved = userService.registerUser(user);
        return ResponseEntity.status(201).body(saved);
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        User found = userService.loginUser(user);
        if (found == null) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
        Map<String, Object> response = new HashMap<>();
        response.put("userId", found.getUserId());
        response.put("username", found.getUsername());
        response.put("role", found.getUserRole());
        return ResponseEntity.ok(response);
    }
}