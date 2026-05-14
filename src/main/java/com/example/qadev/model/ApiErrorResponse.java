package com.example.qadev.model;

public class ApiErrorResponse {

	    private String status;
	    private String message;

	    public ApiErrorResponse(String status, String message) {
	        this.status = status;
	        this.message = message;
	    }

	    public String getStatus() { return status; }
	    public String getMessage() { return message; }
	}

