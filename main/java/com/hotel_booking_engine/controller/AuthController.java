package com.hotel_booking_engine.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotel_booking_engine.dtos.LoginRequest;
import com.hotel_booking_engine.dtos.RegisterRequest;
import com.hotel_booking_engine.models.User;
import com.hotel_booking_engine.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
//	 @GetMapping("/")
//	    public String home() {
//	        return "Welcome to the homepage!";
//	    }

//
    private final UserRepository userRepository;
    
    @Autowired
    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
   
    
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest req) {
        if (userRepository.findByUsername(req.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }

        User user = new User();
        user.setUsername(req.getUsername());
        user.setPassword(req.getPassword());
        user.setRole(req.getRole());
        user.setAccountBalance(req.getAccountBalance());

        userRepository.save(user);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest req) {
        // JWT generation to be added later
        return ResponseEntity.ok("Login simulated (JWT not implemented here)");
    }
}

