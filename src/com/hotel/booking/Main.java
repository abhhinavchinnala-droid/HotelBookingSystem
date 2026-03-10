package com.hotel.booking;

public class Main {

    public static void main(String[] args) {

        BookingManager manager = new BookingManager();

        manager.addRoom(101);
        manager.addRoom(102);

        manager.bookRoom("Alice", 101);
        manager.bookRoom("Bob", 102);

        manager.showBookings();
    }
}