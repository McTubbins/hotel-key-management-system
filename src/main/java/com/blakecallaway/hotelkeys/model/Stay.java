package com.blakecallaway.hotelkeys.model;

import java.time.LocalDate;
import java.util.Objects;

public class Stay {
    private final int id;
    private final Guest guest;
    private final RoomId roomId;
    private final LocalDate checkIn;
    private final LocalDate expectedCheckOut;
    private LocalDate checkOut;

    public Stay(int id, Guest guest, RoomId roomId, LocalDate checkIn, LocalDate expectedCheckOut) {
        this.id = id;
        this.guest = guest;
        this.roomId = Objects.requireNonNull(roomId, "roomId is required");
        this.checkIn = checkIn;
        this.expectedCheckOut = expectedCheckOut;
    }

    public int getId() { return id; }
    public Guest getGuest() { return guest; }
    public RoomId getRoomId() { return roomId; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getExpectedCheckOut() { return expectedCheckOut; }
    public LocalDate getCheckOut() { return checkOut; }
    public void setCheckOut(LocalDate checkOut) { this.checkOut = checkOut; }

    public boolean isActive() {
        return checkOut == null;
    }

    public boolean isOverdue(LocalDate today) {
        return isActive() && today.isAfter(expectedCheckOut);
    }

    @Override
    public boolean equals(Object o) { return o instanceof Stay s && id == s.id; }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return guest.getName() + " in room " + roomId;
    }
}


