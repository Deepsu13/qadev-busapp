package com.example.qadev.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class BookingResponse {

    private String busName;
    private String fromLocation;
    private String toLocation;
    private LocalDate travelDate;
    private LocalTime departureTime;
    private LocalTime arrivalTime;
    private String seatNumber;
    private BigDecimal price;
    private LocalDateTime bookingTime;

    public BookingResponse(
            String busName,
            String fromLocation,
            String toLocation,
            LocalDate travelDate,
            LocalTime departureTime,
            LocalTime arrivalTime,
            String seatNumber,
            BigDecimal price,
            LocalDateTime bookingTime
    ) {
        this.busName = busName;
        this.fromLocation = fromLocation;
        this.toLocation = toLocation;
        this.travelDate = travelDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.seatNumber = seatNumber;
        this.price = price;
        this.bookingTime = bookingTime;
    }

    public String getBusName() { return busName; }
    public String getFromLocation() { return fromLocation; }
    public String getToLocation() { return toLocation; }
    public LocalDate getTravelDate() { return travelDate; }
    public LocalTime getDepartureTime() { return departureTime; }
    public LocalTime getArrivalTime() { return arrivalTime; }
    public String getSeatNumber() { return seatNumber; }
    public BigDecimal getPrice() { return price; }
    public LocalDateTime getBookingTime() { return bookingTime; }
}