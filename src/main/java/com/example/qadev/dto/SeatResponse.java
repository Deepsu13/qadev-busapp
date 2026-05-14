package com.example.qadev.dto;

public class SeatResponse {

    private String seatNumber;
    private boolean booked;

    public SeatResponse(String seatNumber, boolean booked) {
        this.seatNumber = seatNumber;
        this.booked = booked;
    }

    public String getSeatNumber() { return seatNumber; }
    public boolean isBooked() { return booked; }
}