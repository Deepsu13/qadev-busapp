package com.example.qadev.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.qadev.dto.BusResponse;
import com.example.qadev.dto.SeatResponse;
import com.example.qadev.service.BusService;
import com.example.qadev.service.SeatService;

@RestController
@RequestMapping("/api/buses")
public class BusController {

    @Autowired
    private BusService busService;
    
    @Autowired
    private SeatService seatService;

    @GetMapping("/search")
    public List<BusResponse> searchBuses(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam LocalDate date
    ) {
        return busService.searchBuses(from, to, date);
    }

    @GetMapping("/{id}")
    public BusResponse getBusById(@PathVariable Long id) {
        return busService.getBusById(id);
    }
    
    @GetMapping("/{busId}/seats")
    public List<SeatResponse> getSeatsByBus(@PathVariable Long busId) {
        return seatService.getSeatsByBus(busId);
    }
}