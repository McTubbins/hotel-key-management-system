package com.blakecallaway.hotelkeys.repository;

import com.blakecallaway.hotelkeys.model.Room;
import java.util.*;

public class InMemoryRoomRepository implements RoomRepository {
    private final Map<Integer, Room> rooms = new HashMap<>();

    @Override
    public List<Room> findAll() { return new ArrayList<>(rooms.values()); }

    @Override
    public Optional<Room> findByNumber(int roomNumber) {
        return Optional.ofNullable(rooms.get(roomNumber));
    }

    @Override
    public void save(Room room) { rooms.put(room.getRoomNumber(), room); }
}
