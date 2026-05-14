package com.example.qadev.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.qadev.dto.BusRequest;
import com.example.qadev.model.ApiSuccessResponse;
import com.example.qadev.security.JwtUtil;
import com.example.qadev.service.BusService;
import com.example.qadev.service.SeatService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin/buses")
public class AdminBusController {

    @Autowired
    private BusService busService;
    
    @Autowired
    private SeatService seatService;
    
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping
    public ApiSuccessResponse addBus(
            @RequestHeader("Authorization") String authHeader,
            @Valid @RequestBody BusRequest request
    ) {

        validateAdmin(authHeader);

        busService.addBus(request);

        return new ApiSuccessResponse(
                "success",
                "Bus added successfully"
        );
    }
    
    @PostMapping("/{busId}/seats/generate")
    public ApiSuccessResponse generateSeats(
            @RequestHeader("Authorization") String authHeader,
            @PathVariable Long busId,
            @RequestParam int totalSeats
    ) {

        validateAdmin(authHeader);

        String message = seatService.generateSeats(busId, totalSeats);

        return new ApiSuccessResponse("success", message);
    }
    
    private void validateAdmin(String authHeader) {

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Missing token");
        }

        String token = authHeader.substring(7);

        if (!jwtUtil.isTokenValid(token)) {
            throw new RuntimeException("Invalid token");
        }

        String role = jwtUtil.extractRole(token);

        if (!"ADMIN".equals(role)) {
            throw new RuntimeException("Access denied. Admin only.");
        }
    }
}