package com.example.qadev.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.qadev.model.Bus;
import com.example.qadev.model.Seat;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findByBusId(Long busId);

    Optional<Seat> findByBusAndSeatNumber(Bus bus, String seatNumber);
}