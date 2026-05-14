

	package com.example.qadev.controller;

	import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.qadev.model.LoginRequest;
import com.example.qadev.model.LoginResponse;

	@RestController
	@RequestMapping("/api")
	public class LoginPageController {



	    private static final String VALID_USERNAME = "admin";
	    private static final String VALID_PASSWORD = "12345";

	    @PostMapping("/login")

	   public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
	    	//String test = null;
	       // test.length();

	       /* if (request == null) {
	            return ResponseEntity
	                    .badRequest()
	                    .body(new LoginResponse("failed", "Request body is required", null));
	        }*/

	    //public ResponseEntity<LoginResponse> login(@RequestBody(required = false LoginRequest request) {

	        boolean usernameEmpty = request.getUsername() == null || request.getUsername().trim().isEmpty();
	        boolean passwordEmpty = request.getPassword() == null || request.getPassword().trim().isEmpty();

	        if (usernameEmpty && passwordEmpty) {
	            return ResponseEntity
	                    .badRequest()
	                    .body(new LoginResponse("failed", "Username and password are required", null));
	        }

	        if (usernameEmpty) {
	            return ResponseEntity
	                    .badRequest()
	                    .body(new LoginResponse("failed", "Username is required", null));
	        }

	        if (passwordEmpty) {
	            return ResponseEntity
	                    .badRequest()
	                    .body(new LoginResponse("failed", "Password is required", null));
	        }

	        if (VALID_USERNAME.equals(request.getUsername()) && VALID_PASSWORD.equals(request.getPassword())) {
	            return ResponseEntity
	                    .ok(new LoginResponse("success", "Login successful", "ADMIN"));
	        }

	        return ResponseEntity
	                .status(HttpStatus.UNAUTHORIZED)
	                .body(new LoginResponse("failed", "Invalid username or password", null));
	    }
	}


