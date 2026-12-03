package com.blakecallaway.hotelkeys.model;

import java.time.LocalDate;
import java.util.Objects;

public class Stay {
    private final int id;
    private final Guest guest;
    private final int roomNumber;
    private final LocalDate checkIn;
    private final LocalDate expectedCheckOut;
    private LocalDate checkOut;

    public Stay(int id, Guest guest, int roomNumber, LocalDate checkIn, LocalDate expectedCheckOut) {
        this.id = id;
        this.guest = guest;
        this.roomNumber = roomNumber;
        this.checkIn = checkIn;
        this.expectedCheckOut = expectedCheckOut;
    }

    public int getId() { return id; }
    public Guest getGuest() { return guest; }
    public int getRoomNumber() { return roomNumber; }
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
        return guest.getName() + " in room " + roomNumber;
    }
}


