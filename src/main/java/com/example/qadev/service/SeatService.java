package com.example.qadev.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.qadev.dto.SeatResponse;
import com.example.qadev.model.Bus;
import com.example.qadev.model.Seat;
import com.example.qadev.repository.BusRepository;
import com.example.qadev.repository.SeatRepository;

@Service
public class SeatService {

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private BusRepository busRepository;

    public String generateSeats(Long busId, int totalSeats) {

        Bus bus = busRepository.findById(busId)
                .orElseThrow(() -> new RuntimeException("Bus not found"));

        if (!seatRepository.findByBusId(busId).isEmpty()) {
            throw new RuntimeException("Seats already generated for this bus");
        }

        List<Seat> seats = new ArrayList<>();

        for (int i = 1; i <= totalSeats; i++) {
            Seat seat = new Seat();
            seat.setSeatNumber("A" + i);
            seat.setBooked(false);
            seat.setBus(bus);
            seats.add(seat);
        }

        seatRepository.saveAll(seats);

        return "Seats generated successfully";
    }

    public List<SeatResponse> getSeatsByBus(Long busId) {

        busRepository.findById(busId)
                .orElseThrow(() -> new RuntimeException("Bus not found"));

        return seatRepository.findByBusId(busId)
                .stream()
                .map(seat -> new SeatResponse(
                        seat.getSeatNumber(),
                        seat.isBooked()
                ))
                .collect(Collectors.toList());
    }
}