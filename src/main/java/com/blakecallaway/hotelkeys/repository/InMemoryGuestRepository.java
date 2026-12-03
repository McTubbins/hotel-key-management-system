package com.blakecallaway.hotelkeys.repository;

import com.blakecallaway.hotelkeys.model.Guest;
import java.util.*;

public class InMemoryGuestRepository implements GuestRepository {
    private final Map<Integer, Guest> guests = new HashMap<>();

    @Override
    public void save (Guest guest) {
        guests.put(guest.getId(), guest);
    }

    @Override
    public Optional<Guest> findById(int id) {
        return Optional.ofNullable(guests.get(id));
    }

    @Override
    public List<Guest> findAll() {
        return new ArrayList<>(guests.values());
    }
}
