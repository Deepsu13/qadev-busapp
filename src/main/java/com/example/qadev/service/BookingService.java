package com.example.qadev.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.qadev.dto.BookingRequest;
import com.example.qadev.dto.BookingResponse;
import com.example.qadev.model.Booking;
import com.example.qadev.model.Bus;
import com.example.qadev.model.Seat;
import com.example.qadev.model.User;
import com.example.qadev.repository.BookingRepository;
import com.example.qadev.repository.BusRepository;
import com.example.qadev.repository.SeatRepository;
import com.example.qadev.repository.UserRepository;
import com.example.qadev.security.JwtUtil;

import jakarta.transaction.Transactional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private BusRepository busRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Transactional
    public String bookSeat(String authHeader, BookingRequest request) {

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Missing token");
        }

        String token = authHeader.substring(7);

        if (!jwtUtil.isTokenValid(token)) {
            throw new RuntimeException("Invalid token");
        }

        String email = jwtUtil.extractEmail(token);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Bus bus = busRepository.findById(request.getBusId())
                .orElseThrow(() -> new RuntimeException("Bus not found"));

        Seat seat = seatRepository.findByBusAndSeatNumber(bus, request.getSeatNumber())
                .orElseThrow(() -> new RuntimeException("Seat not found"));

        if (seat.isBooked()) {
            throw new RuntimeException("Seat already booked");
        }

        seat.setBooked(true);
        seatRepository.save(seat);

        bus.setAvailableSeats(bus.getAvailableSeats() - 1);
        busRepository.save(bus);

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setBus(bus);
        booking.setSeat(seat);

        bookingRepository.save(booking);

        return "Booking successful";
    }
    
    public List<BookingResponse> getMyBookings(String authHeader) {

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Missing token");
        }

        String token = authHeader.substring(7);

        if (!jwtUtil.isTokenValid(token)) {
            throw new RuntimeException("Invalid token");
        }

        String email = jwtUtil.extractEmail(token);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Booking> bookings = bookingRepository.findByUser(user);

        return bookings.stream()
                .map(booking -> new BookingResponse(
                        booking.getBus().getBusName(),
                        booking.getBus().getFromLocation(),
                        booking.getBus().getToLocation(),
                        booking.getBus().getTravelDate(),
                        booking.getBus().getDepartureTime(),
                        booking.getBus().getArrivalTime(),
                        booking.getSeat().getSeatNumber(),
                        booking.getBus().getPrice(),
                        booking.getBookingTime()
                ))
                .collect(Collectors.toList());
    }
}