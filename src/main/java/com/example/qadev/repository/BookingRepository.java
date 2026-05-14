package com.example.qadev.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.qadev.model.Booking;
import com.example.qadev.model.User;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUser(User user);
}