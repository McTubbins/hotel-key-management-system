package com.blakecallaway.hotelkeys.repository;

import com.blakecallaway.hotelkeys.model.Room;
import com.blakecallaway.hotelkeys.model.RoomId;
import java.util.*;

public class InMemoryRoomRepository implements RoomRepository {
    private final Map<RoomId, Room> rooms = new HashMap<>();

    @Override
    public List<Room> findAll() { return new ArrayList<>(rooms.values()); }

    @Override
    public Optional<Room> findById(RoomId id) {
        return Optional.ofNullable(rooms.get(id));
    }

    @Override
    public List<Room> findByBuilding(String buildingCode) {
        String code = buildingCode.trim().toUpperCase();
        List<Room> result = new ArrayList<>();
        for (Room room : rooms.values()) {
            if (room.getBuildilngCode().equals(code)) {
                result.add(room);
            }
        }
        result.sort(Comparator.comparingInt(Room::getRoomNumber));
        return result;
    }

    @Override
    public void save(Room room) { rooms.put(room.getId(), room); }
}
