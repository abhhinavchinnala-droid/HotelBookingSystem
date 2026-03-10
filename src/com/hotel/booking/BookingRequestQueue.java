package com.hotel.booking;

import java.util.LinkedList;
import java.util.Queue;

public class BookingRequestQueue {

    private Queue<Reservation> bookingQueue;

    public BookingRequestQueue() {
        bookingQueue = new LinkedList<>();
    }

    // Add booking request
    public void addRequest(Reservation reservation) {
        bookingQueue.offer(reservation);
        System.out.println("Request added for " + reservation.getGuestName());
    }

    // View queued requests
    public void displayQueue() {
        System.out.println("\nBooking Request Queue:");

        for (Reservation r : bookingQueue) {
            r.displayReservation();
        }
    }
}