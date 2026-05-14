package com.example.qadev.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.qadev.model.Bus;

public interface BusRepository extends JpaRepository<Bus, Long> {

    List<Bus> findByFromLocationIgnoreCaseAndToLocationIgnoreCaseAndTravelDate(
            String fromLocation,
            String toLocation,
            LocalDate travelDate
    );
}