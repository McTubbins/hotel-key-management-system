package com.blakecallaway.hotelkeys.model;

import java.util.Objects;

public class Room {
    private final int roomNumber;
    private final int floor;
    private final String type;
    private RoomStatus status;

    public Room(int roomNumber, int floor, String type) {
        this.roomNumber = roomNumber;
        this.floor = floor;
        this.type = type;
        this.status = RoomStatus.AVAILABLE;
    }

    public int getRoomNumber() { return roomNumber; }
    public int getFloor() { return floor; }
    public String getType() { return type; }
    public RoomStatus getStatus() { return status; }
    public void setStatus(RoomStatus status) {this.status = status; }

    @Override
    public String toString() {
        return "Room " + roomNumber + " (" + status + ")";
    }

}
