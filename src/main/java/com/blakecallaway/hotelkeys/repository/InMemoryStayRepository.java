package com.blakecallaway.hotelkeys.repository;

import com.blakecallaway.hotelkeys.model.RoomId;
import com.blakecallaway.hotelkeys.model.Stay;

import java.util.*;

public class InMemoryStayRepository implements StayRepository {
    private final Map<Integer, Stay> stays = new HashMap<>();

    @Override
    public void save (Stay stay) {
        stays.put(stay.getId(), stay);
    }

    @Override
    public Optional<Stay> findById(int id) {
        return Optional.ofNullable(stays.get(id));
    }

    @Override
    public List<Stay> findAll() {
        return new ArrayList<>(stays.values());
    }

    @Override
    public List<Stay> findByRoom(RoomId roomId) {
        List<Stay> result = new ArrayList<>();
        for (Stay s : stays.values()) {
            if (s.getRoomId().equals(roomId)) {
                result.add(s);
            }
        }
        return result;
    }
}
