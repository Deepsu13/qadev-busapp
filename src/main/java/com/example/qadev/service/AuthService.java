
	package com.example.qadev.service;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;

import com.example.qadev.dto.LoginRequest;
import com.example.qadev.dto.RegisterRequest;
	import com.example.qadev.model.User;
	import com.example.qadev.repository.UserRepository;
	import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

	@Service
	public class AuthService {
		private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
		
	    @Autowired
	    private UserRepository userRepository;

	    public String register(RegisterRequest request) {

	        // Check password match
	        if (!request.getPassword().equals(request.getConfirmPassword())) {
	        	throw new RuntimeException("Passwords do not match");
	        }

	        // Check existing email
	        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
	        	throw new RuntimeException("Email already exists");
	        }

	        // Check existing phone
	        if (userRepository.findByPhone(request.getPhone()).isPresent()) {
	        	throw new RuntimeException("Phone number already exists");
	        }

	        // Create user object
	        User user = new User();

	        user.setFullName(request.getFullName());
	        user.setEmail(request.getEmail());
	        user.setPhone(request.getPhone());

	        // Temporary plain password
	        // Later we will hash using BCrypt
	      //  user.setPasswordHash(request.getPassword());
	        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));

	        // Save to database
	        userRepository.save(user);

	        return "Registration successful";
	    }
	    
	    public String login(LoginRequest request) {

	        User user = userRepository.findByEmail(request.getEmail())
	                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

	        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
	            throw new RuntimeException("Invalid email or password");
	        }

	        return "Login successful";
	    }
	}


