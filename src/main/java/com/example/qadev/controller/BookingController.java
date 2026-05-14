package com.example.qadev.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.qadev.dto.BookingRequest;
import com.example.qadev.dto.BookingResponse;
import com.example.qadev.model.ApiSuccessResponse;
import com.example.qadev.service.BookingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public ApiSuccessResponse bookSeat(
            @RequestHeader("Authorization") String authHeader,
            @Valid @RequestBody BookingRequest request
    ) {
        String message = bookingService.bookSeat(authHeader, request);
        return new ApiSuccessResponse("success", message);
    }

    @GetMapping("/my-bookings")
    public List<BookingResponse> getMyBookings(
            @RequestHeader("Authorization") String authHeader
    ) {
        return bookingService.getMyBookings(authHeader);
    }
}