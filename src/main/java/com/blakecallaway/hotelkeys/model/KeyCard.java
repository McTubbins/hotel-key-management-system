package com.blakecallaway.hotelkeys.model;

import java.util.Objects;
import java.time.LocalDateTime;
import java.util.UUID;

public class KeyCard {
    private final String keyCode;
    private final int roomNumber;
    private KeyStatus status;
    private final LocalDateTime issuedAt;

    public KeyCard(int roomNumber) {
        this.keyCode = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.roomNumber = roomNumber;
        this.status = KeyStatus.ACTIVE;
        this.issuedAt = LocalDateTime.now();
    }

    public String getKeyCode() { return keyCode; }
    public int getRoomNumber() { return roomNumber; }
    public KeyStatus getStatus() { return status; }
    public LocalDateTime getIssuedAt() { return issuedAt; }
    public void setStatus(KeyStatus status) { this.status = status; }

    @Override

    public String toString() {
        return "Key " + keyCode + " for Room: " + roomNumber + " ( " + status + ")";
    }
}
