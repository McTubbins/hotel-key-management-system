package com.blakecallaway.hotelkeys.service;

import com.blakecallaway.hotelkeys.model.KeyCard;
import com.blakecallaway.hotelkeys.model.KeyStatus;
import com.blakecallaway.hotelkeys.model.Room;
import com.blakecallaway.hotelkeys.model.RoomStatus;
import com.blakecallaway.hotelkeys.repository.KeyRepository;
import com.blakecallaway.hotelkeys.repository.RoomRepository;

import java.security.Key;
import java.util.List;

public class KeyService {
    private final RoomRepository roomRepo;
    private final KeyRepository keyRepo;

    public KeyService(RoomRepository roomRepo, KeyRepository keyRepo) {
        this.roomRepo = roomRepo;
        this.keyRepo = keyRepo;
    }

    public KeyCard issueKey(int roomNumber) {
        Room room = roomRepo.findByNumber(roomNumber).orElseThrow(() -> new IllegalArgumentException("Room " + roomNumber + " not found"));

        if (room.getStatus() == RoomStatus.MAINTENANCE) {
            throw new IllegalStateException("Room " + roomNumber + " is under maintenance");
        }

        for (KeyCard existing : keyRepo.findByRoom(roomNumber)) {
            if (existing.getStatus() == KeyStatus.ACTIVE) {
                existing.setStatus(KeyStatus.REVOKED);
                keyRepo.save(existing);
            }
        }

        KeyCard card = new KeyCard(roomNumber);
        keyRepo.save(card);
        return card;
    }

    public void revokeKey(String keyCode) {
        KeyCard key = keyRepo.findByCode(keyCode).orElseThrow(() -> new IllegalArgumentException("Key " + keyCode + " not found"));
        key.setStatus(KeyStatus.REVOKED);
        keyRepo.save(key);
    }

    public List<KeyCard> getKeysForRoom(int roomNumber) {
        return keyRepo.findByRoom(roomNumber);
    }
}
