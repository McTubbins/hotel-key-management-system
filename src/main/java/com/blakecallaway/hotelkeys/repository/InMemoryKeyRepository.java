package com.blakecallaway.hotelkeys.repository;

import com.blakecallaway.hotelkeys.model.KeyCard;
import com.blakecallaway.hotelkeys.model.RoomId;

import java.util.*;

public class InMemoryKeyRepository implements KeyRepository {
    private final Map<String, KeyCard> keys = new HashMap<>();

    @Override
    public void save(KeyCard key) {
        keys.put(key.getKeyCode(), key);
    }

    @Override
    public Optional<KeyCard> findByCode(String keyCode) {
        return Optional.ofNullable(keys.get(keyCode));
    }

    @Override
    public List<KeyCard> findByRoom(RoomId roomId) {
        List<KeyCard> result = new ArrayList<>();
        for (KeyCard k : keys.values()) {
            if (k.getRoomId().equals(roomId)) {
                result.add(k);
            }
        }
        return result;
    }

    @Override
    public List<KeyCard> findAll() {
        return new ArrayList<>(keys.values());
    }
}
