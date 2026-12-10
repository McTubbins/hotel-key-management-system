package com.blakecallaway.hotelkeys.service;

import com.blakecallaway.hotelkeys.model.KeyCard;
import com.blakecallaway.hotelkeys.model.KeyStatus;
import com.blakecallaway.hotelkeys.model.Room;
import com.blakecallaway.hotelkeys.model.RoomId;
import com.blakecallaway.hotelkeys.model.RoomStatus;
import com.blakecallaway.hotelkeys.repository.KeyRepository;
import com.blakecallaway.hotelkeys.repository.RoomRepository;

import java.util.Optional;
import java.util.List;

public class KeyService {
    private final RoomRepository roomRepo;
    private final KeyRepository keyRepo;

    public KeyService(RoomRepository roomRepo, KeyRepository keyRepo) {
        this.roomRepo = roomRepo;
        this.keyRepo = keyRepo;
    }

    public KeyCard issueKey(RoomId roomId) {
        Room room = roomRepo.findById(roomId).orElseThrow(() -> new IllegalArgumentException("Room " + roomId + " not found"));

        if (room.getStatus() == RoomStatus.MAINTENANCE) {
            throw new IllegalStateException("Room " + roomId + " is under maintenance");
        }

        for (KeyCard existing : keyRepo.findByRoom(roomId)) {
            if (existing.getStatus() == KeyStatus.ACTIVE) {
                existing.setStatus(KeyStatus.REVOKED);
                keyRepo.save(existing);
            }
        }

        KeyCard card = new KeyCard(roomId);
        keyRepo.save(card);
        return card;
    }

    public void revokeKey(String keyCode) {
        KeyCard key = keyRepo.findByCode(keyCode).orElseThrow(() -> new IllegalArgumentException("Key " + keyCode + " not found"));
        key.setStatus(KeyStatus.REVOKED);
        keyRepo.save(key);
    }

    public List<KeyCard> getKeysForRoom(RoomId roomId) {
        return keyRepo.findByRoom(roomId);
    }

    public Optional<KeyCard> getActiveKey(RoomId roomId) {
        return keyRepo.findByRoom(roomId).stream().filter(k -> k.getStatus() == KeyStatus.ACTIVE).findFirst();
    }
}
