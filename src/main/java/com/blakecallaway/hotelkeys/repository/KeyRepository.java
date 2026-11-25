package com.blakecallaway.hotelkeys.repository;

import com.blakecallaway.hotelkeys.model.KeyCard;
import java.util.List;
import java.util.Optional;

public interface KeyRepository {
    void save(KeyCard key);
    Optional<KeyCard> findByCode(String keyCode);
    List<KeyCard> findByRoom(int roomNumber);
    List<KeyCard> findAll();
}
