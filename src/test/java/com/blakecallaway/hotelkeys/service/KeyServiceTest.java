package com.blakecallaway.hotelkeys.service;

import com.blakecallaway.hotelkeys.model.KeyCard;
import com.blakecallaway.hotelkeys.model.KeyStatus;
import com.blakecallaway.hotelkeys.model.Room;
import com.blakecallaway.hotelkeys.model.RoomStatus;
import com.blakecallaway.hotelkeys.repository.InMemoryKeyRepository;
import com.blakecallaway.hotelkeys.repository.InMemoryRoomRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KeyServiceTest {
    private InMemoryRoomRepository roomRepo;
    private InMemoryKeyRepository keyRepo;
    private KeyService service;

    @BeforeEach
    void setUp() {
        roomRepo = new InMemoryRoomRepository();
        keyRepo = new InMemoryKeyRepository();
        service = new KeyService(roomRepo, keyRepo);
        roomRepo.save(new Room(101, 1, "Single"));
        roomRepo.save(new Room(102, 1, "Double"));
    }

    @Test
    void issueKeyReturnsActiveKeyForThatRoom() {
        KeyCard key = service.issueKey(101);

        assertEquals(101, key.getRoomNumber());
        assertEquals(KeyStatus.ACTIVE, key.getStatus());
    }

    @Test
    void issuedKeyIsStoredInRepository() {
        KeyCard key = service.issueKey(101);

        assertTrue(keyRepo.findByCode(key.getKeyCode()).isPresent());
    }

    @Test
    void issuingKeyForOneRoomDoesNotAffectAnotherRoom() {
        KeyCard room101Key = service.issueKey(101);
        service.issueKey(102);

        assertEquals(KeyStatus.ACTIVE, room101Key.getStatus());
    }

    @Test
    void issueKeyForUnknownRoomThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.issueKey(999));
    }

    @Test
    void issueKeyForMaintenanceRoomThrows() {
        Room room = roomRepo.findByNumber(101).orElseThrow();
        room.setStatus(RoomStatus.MAINTENANCE);
        roomRepo.save(room);

        assertThrows(IllegalStateException.class, () -> service.issueKey(101));
    }

    @Test
    void revokeKeySetsStatusToRevoked() {
        KeyCard key = service.issueKey(101);

        service.revokeKey(key.getKeyCode());

        assertEquals(KeyStatus.REVOKED, key.getStatus());
    }

    @Test
    void revokeUnknownKeyThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.revokeKey("NOPE"));
    }

    @Test
    void getKeysForRoomReturnsAllKeysIncludingRevoked() {
        service.issueKey(101);
        service.issueKey(101);
        service.issueKey(102);

        assertEquals(2, service.getKeysForRoom(101).size());
    }
}