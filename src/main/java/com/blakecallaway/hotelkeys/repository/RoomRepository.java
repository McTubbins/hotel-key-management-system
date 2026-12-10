package com.blakecallaway.hotelkeys.repository;

import com.blakecallaway.hotelkeys.model.Room;
import com.blakecallaway.hotelkeys.model.RoomId;

import java.util.List;
import java.util.Optional;

public interface RoomRepository {
    List<Room> findAll();
    //Optional: wrapped saying method may/may not return a value
    Optional<Room> findById(RoomId id);
    List<Room> findByBuilding(String buildingCode);
    void save(Room room);
}
