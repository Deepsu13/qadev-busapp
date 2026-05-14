package com.example.qadev.model;

	public class LoginResponse {
	    private String status;
	    private String message;
	    private String role;

	    public LoginResponse(String status, String message, String role) {
	        this.status = status;
	        this.message = message;
	        this.role = role;
	    }

	    public String getStatus() { return status; }
	    public String getMessage() { return message; }
	    public String getRole() { return role; }
	}

