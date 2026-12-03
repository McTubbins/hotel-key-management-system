package com.blakecallaway.hotelkeys.repository;

import com.blakecallaway.hotelkeys.model.Guest;
import java.util.List;
import java.util.Optional;

public interface GuestRepository {
    void save(Guest guest);
    Optional<Guest> findById(int id);
    List<Guest> findAll();
}
