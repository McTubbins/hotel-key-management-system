package com.blakecallaway.hotelkeys.repository;

import com.blakecallaway.hotelkeys.model.Room;
import java.util.List;
import java.util.Optional;

public interface RoomRepository {
    List<Room> findAll();
    //Optional: wrapped saying method may/may not return a value
    Optional<Room> findByNumber(int roomNumber);
    void save(Room room);
}
