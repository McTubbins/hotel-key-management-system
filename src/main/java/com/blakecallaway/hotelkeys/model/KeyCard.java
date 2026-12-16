package com.blakecallaway.hotelkeys.model;

import java.util.Objects;
import java.time.LocalDateTime;
import java.util.UUID;

public class KeyCard {
    private final String keyCode;
    private final RoomId roomId;
    private KeyStatus status;
    private final LocalDateTime issuedAt;
    private final String label;

    public KeyCard(RoomId roomId, String label) {
        this.keyCode = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.roomId = Objects.requireNonNull(roomId, "roomId is required");
        this.label = (label == null || label.isBlank()) ? null : label.trim();
        this.status = KeyStatus.ACTIVE;
        this.issuedAt = LocalDateTime.now();
    }

    public KeyCard(RoomId roomId) {
        this(roomId, null);
    }

    public String getKeyCode() { return keyCode; }
    public RoomId getRoomId() { return roomId; }
    public KeyStatus getStatus() { return status; }
    public LocalDateTime getIssuedAt() { return issuedAt; }
    public void setStatus(KeyStatus status) { this.status = status; }
    public String getLabel() { return label; }

    @Override
    public String toString() {
        return "Key " + keyCode + " for Room: " + roomId + " ( " + status + ")";
    }
}
