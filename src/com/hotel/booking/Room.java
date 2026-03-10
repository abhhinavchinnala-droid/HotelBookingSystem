package com.hotel.booking;

public class Room {

    private int roomNumber;
    private boolean booked;

    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
        this.booked = false;
    }

    public boolean isBooked() {
        return booked;
    }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }
}