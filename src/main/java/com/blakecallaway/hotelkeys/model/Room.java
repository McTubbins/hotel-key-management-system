package com.blakecallaway.hotelkeys.model;

import java.util.Objects;

public class Room {
    private final RoomId id;
    private final int floor;
    private final String type;
    private RoomStatus status;

    public Room(RoomId id, int floor, String type) {
        this.id = id;
        this.floor = floor;
        this.type = type;
        this.status = RoomStatus.AVAILABLE;
    }

    public RoomId getId() { return id; }
    public String getBuildilngCode() { return id.buildingCode(); }
    public int getRoomNumber() { return id.roomNumber(); }
    public int getFloor() { return floor; }
    public String getType() { return type; }
    public RoomStatus getStatus() { return status; }
    public void setStatus(RoomStatus status) {this.status = status; }

    @Override
    public boolean equals(Object o) {
        return o instanceof Room r && id.equals(r.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return "Room " + id + " (" + status + ")";
    }

}
