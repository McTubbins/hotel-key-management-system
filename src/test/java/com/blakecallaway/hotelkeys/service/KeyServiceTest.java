package com.blakecallaway.hotelkeys.service;

import com.blakecallaway.hotelkeys.model.KeyCard;
import com.blakecallaway.hotelkeys.model.KeyStatus;
import com.blakecallaway.hotelkeys.model.Room;
import com.blakecallaway.hotelkeys.model.RoomId;
import com.blakecallaway.hotelkeys.model.RoomStatus;
import com.blakecallaway.hotelkeys.repository.InMemoryKeyRepository;
import com.blakecallaway.hotelkeys.repository.InMemoryRoomRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class KeyServiceTest {

    private static final RoomId R101 = new RoomId("MAIN", 101);
    private static final RoomId R102 = new RoomId("MAIN", 102);
    private static final RoomId ANNEX101 = new RoomId("ANNEX", 101);

    private InMemoryRoomRepository roomRepo;
    private InMemoryKeyRepository keyRepo;
    private KeyService service;

    @BeforeEach
    void setUp() {
        roomRepo = new InMemoryRoomRepository();
        keyRepo = new InMemoryKeyRepository();
        service = new KeyService(roomRepo, keyRepo);

        roomRepo.save(new Room(R101, 1, "Single"));
        roomRepo.save(new Room(R102, 1, "Double"));
        roomRepo.save(new Room(ANNEX101, 1, "Single"));
    }

    @Test
    void issueKeyReturnsActiveKeyForThatRoom() {
        KeyCard key = service.issueKey(R101);

        assertEquals(R101, key.getRoomId());
        assertEquals(KeyStatus.ACTIVE, key.getStatus());
    }

    @Test
    void issuedKeyIsStoredInRepository() {
        KeyCard key = service.issueKey(R101);

        assertTrue(keyRepo.findByCode(key.getKeyCode()).isPresent());
    }

    @Test
    void issuingSecondKeyRevokesTheFirst() {
        KeyCard first = service.issueKey(R101);
        KeyCard second = service.issueKey(R101);

        assertEquals(KeyStatus.REVOKED, first.getStatus());
        assertEquals(KeyStatus.ACTIVE, second.getStatus());
    }

    @Test
    void issuingKeyForOneRoomDoesNotAffectAnotherRoom() {
        KeyCard room101Key = service.issueKey(R101);
        service.issueKey(R102);

        assertEquals(KeyStatus.ACTIVE, room101Key.getStatus());
    }

    @Test
    void sameRoomNumberInDifferentBuildingsKeepsBothKeysActive() {
        KeyCard mainKey = service.issueKey(R101);
        KeyCard annexKey = service.issueKey(ANNEX101);

        assertEquals(KeyStatus.ACTIVE, mainKey.getStatus());
        assertEquals(KeyStatus.ACTIVE, annexKey.getStatus());
    }

    @Test
    void issueKeyForUnknownRoomThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.issueKey(new RoomId("MAIN", 999)));
    }

    @Test
    void issueKeyForUnknownBuildingThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> service.issueKey(new RoomId("NOPE", 101)));
    }

    @Test
    void issueKeyForMaintenanceRoomThrows() {
        Room room = roomRepo.findById(R101).orElseThrow();
        room.setStatus(RoomStatus.MAINTENANCE);
        roomRepo.save(room);

        assertThrows(IllegalStateException.class, () -> service.issueKey(R101));
    }

    @Test
    void revokeKeySetsStatusToRevoked() {
        KeyCard key = service.issueKey(R101);

        service.revokeKey(key.getKeyCode());

        assertEquals(KeyStatus.REVOKED, key.getStatus());
    }

    @Test
    void revokeUnknownKeyThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.revokeKey("NOPE"));
    }

    @Test
    void getKeysForRoomReturnsAllKeysIncludingRevoked() {
        service.issueKey(R101);
        service.issueKey(R101);
        service.issueKey(R102);

        assertEquals(2, service.getKeysForRoom(R101).size());
    }

    @Test
    void getKeysForRoomOnlyReturnsKeysFromThatBuilding() {
        service.issueKey(R101);
        service.issueKey(ANNEX101);

        assertEquals(1, service.getKeysForRoom(R101).size());
        assertEquals(1, service.getKeysForRoom(ANNEX101).size());
    }

    @Test
    void getActiveKeyReturnsTheKeyThatWasJustIssued() {
        KeyCard issued = service.issueKey(R101);

        Optional<KeyCard> active = service.getActiveKey(R101);

        assertTrue(active.isPresent());
        assertEquals(issued.getKeyCode(), active.get().getKeyCode());
    }

    @Test
    void getActiveKeyReturnsEmptyWhenRoomHasNoKeys() {
        assertTrue(service.getActiveKey(R101).isEmpty());
    }

    @Test
    void getActiveKeyReturnsEmptyWhenOnlyKeyWasRevoked() {
        KeyCard key = service.issueKey(R101);
        service.revokeKey(key.getKeyCode());

        assertTrue(service.getActiveKey(R101).isEmpty());
    }

    @Test
    void getActiveKeyReturnsNewestKeyAfterReissue() {
        service.issueKey(R101);
        KeyCard second = service.issueKey(R101);

        assertEquals(second.getKeyCode(), service.getActiveKey(R101).orElseThrow().getKeyCode());
    }
}