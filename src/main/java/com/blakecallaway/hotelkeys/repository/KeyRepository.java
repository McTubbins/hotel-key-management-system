package com.blakecallaway.hotelkeys.repository;

import com.blakecallaway.hotelkeys.model.KeyCard;
import com.blakecallaway.hotelkeys.model.RoomId;

import java.util.List;
import java.util.Optional;

public interface KeyRepository {
    void save(KeyCard key);
    Optional<KeyCard> findByCode(String keyCode);
    List<KeyCard> findByRoom(RoomId roomId);
    List<KeyCard> findAll();
}
