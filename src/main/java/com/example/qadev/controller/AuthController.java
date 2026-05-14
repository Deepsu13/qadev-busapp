package com.example.qadev.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.qadev.dto.LoginRequest;
import com.example.qadev.dto.RegisterRequest;
import com.example.qadev.model.ApiSuccessResponse;
import com.example.qadev.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ApiSuccessResponse register(@Valid @RequestBody RegisterRequest request) {
        String message = authService.register(request);
        return new ApiSuccessResponse("success", message);
    }

    @PostMapping("/login")
    public ApiSuccessResponse login(@Valid @RequestBody LoginRequest request) {
        String message = authService.login(request);
        return new ApiSuccessResponse("success", message);
    }
}