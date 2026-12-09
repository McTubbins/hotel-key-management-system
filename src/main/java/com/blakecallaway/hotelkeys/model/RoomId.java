package com.blakecallaway.hotelkeys.model;

public record RoomId(String buildingCode, int roomNumber) {
    public RoomId {
        if (buildingCode == null || buildingCode.isBlank()) {
            throw new IllegalArgumentException("Building code is required");
        }
        buildingCode = buildingCode.trim().toUpperCase();
    }

    @Override
    public String toString() {
        return buildingCode + "-" + roomNumber;
    }
}
