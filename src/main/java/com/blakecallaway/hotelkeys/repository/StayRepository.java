package com.blakecallaway.hotelkeys.repository;

import com.blakecallaway.hotelkeys.model.RoomId;
import com.blakecallaway.hotelkeys.model.Stay;

import java.util.List;
import java.util.Optional;

public interface StayRepository {
    void save(Stay stay);
    Optional<Stay> findById(int id);
    List<Stay> findAll();
    List<Stay> findByRoom(RoomId roomId);
}
