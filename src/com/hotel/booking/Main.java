package com.hotel.booking;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Room objects
        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Inventory
        RoomInventory inventory = new RoomInventory();

        // Store room domain objects
        List<Room> rooms = new ArrayList<>();
        rooms.add(single);
        rooms.add(doubleRoom);
        rooms.add(suite);

        // Search service
        SearchService searchService = new SearchService(inventory);

        // Guest searches for rooms
        searchService.searchAvailableRooms(rooms);
    }
}