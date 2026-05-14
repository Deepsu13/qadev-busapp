package com.example.qadev.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.qadev.model.Bus;
import com.example.qadev.repository.BusRepository;
import com.example.qadev.dto.BusRequest;
import com.example.qadev.dto.BusResponse;

@Service
public class BusService {

    @Autowired
    private BusRepository busRepository;

  
    
    public List<BusResponse> searchBuses(String from, String to, LocalDate date) {

        List<Bus> buses = busRepository
                .findByFromLocationIgnoreCaseAndToLocationIgnoreCaseAndTravelDate(
                        from,
                        to,
                        date
                );

        return buses.stream()
                .map(bus -> new BusResponse(
                        bus.getId(),
                        bus.getBusName(),
                        bus.getFromLocation(),
                        bus.getToLocation(),
                        bus.getTravelDate(),
                        bus.getDepartureTime(),
                        bus.getArrivalTime(),
                        bus.getPrice(),
                        bus.getAvailableSeats()
                ))
                .collect(Collectors.toList());
    }
    
    public Bus addBus(BusRequest request) {

        if (request.getAvailableSeats() > request.getTotalSeats()) {
            throw new RuntimeException("Available seats cannot be greater than total seats");
        }

        Bus bus = new Bus();
        bus.setBusName(request.getBusName());
        bus.setFromLocation(request.getFromLocation());
        bus.setToLocation(request.getToLocation());
        bus.setTravelDate(request.getTravelDate());
        bus.setDepartureTime(request.getDepartureTime());
        bus.setArrivalTime(request.getArrivalTime());
        bus.setPrice(request.getPrice());
        bus.setTotalSeats(request.getTotalSeats());
        bus.setAvailableSeats(request.getAvailableSeats());

        return busRepository.save(bus);
    }
    
    public BusResponse getBusById(Long busId) {

        Bus bus = busRepository.findById(busId)
                .orElseThrow(() -> new RuntimeException("Bus not found"));

        return new BusResponse(
                bus.getId(),
                bus.getBusName(),
                bus.getFromLocation(),
                bus.getToLocation(),
                bus.getTravelDate(),
                bus.getDepartureTime(),
                bus.getArrivalTime(),
                bus.getPrice(),
                bus.getAvailableSeats()
        );
    }
}