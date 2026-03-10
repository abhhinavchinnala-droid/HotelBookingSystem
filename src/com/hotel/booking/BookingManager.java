package com.hotel.booking;

import java.util.*;

public class BookingManager {

    Map<Integer, Room> rooms = new HashMap<>();
    List<Booking> bookings = new ArrayList<>();

    // Add a room
    public void addRoom(int roomNumber) {
        rooms.put(roomNumber, new Room(roomNumber));
    }

    // Book a room
    public void bookRoom(String customerName, int roomNumber) {

        Room room = rooms.get(roomNumber);

        if (room == null) {
            System.out.println("Room does not exist.");
            return;
        }

        if (room.isBooked()) {
            System.out.println("Room already booked.");
            return;
        }

        room.setBooked(true);
        Booking booking = new Booking(customerName, roomNumber);
        bookings.add(booking);

        System.out.println("Room " + roomNumber + " booked for " + customerName);
    }

    // Show bookings
    public void showBookings() {

        System.out.println("\nCurrent Bookings");
        System.out.println("----------------");

        for (Booking b : bookings) {
            System.out.println(b.getCustomerName() + " -> Room " + b.getRoomNumber());
        }
    }
}