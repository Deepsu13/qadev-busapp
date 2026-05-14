package com.example.qadev.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class BusResponse {

    private Long id;
    private String busName;
    private String fromLocation;
    private String toLocation;
    private LocalDate travelDate;
    private LocalTime departureTime;
    private LocalTime arrivalTime;
    private BigDecimal price;
    private Integer availableSeats;

    public BusResponse(Long id, String busName, String fromLocation, String toLocation,
                       LocalDate travelDate, LocalTime departureTime, LocalTime arrivalTime,
                       BigDecimal price, Integer availableSeats) {
        this.id = id;
        this.busName = busName;
        this.fromLocation = fromLocation;
        this.toLocation = toLocation;
        this.travelDate = travelDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.availableSeats = availableSeats;
    }

    public Long getId() { return id; }
    public String getBusName() { return busName; }
    public String getFromLocation() { return fromLocation; }
    public String getToLocation() { return toLocation; }
    public LocalDate getTravelDate() { return travelDate; }
    public LocalTime getDepartureTime() { return departureTime; }
    public LocalTime getArrivalTime() { return arrivalTime; }
    public BigDecimal getPrice() { return price; }
    public Integer getAvailableSeats() { return availableSeats; }
}