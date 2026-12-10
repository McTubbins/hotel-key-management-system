package com.blakecallaway.hotelkeys.repository;

import com.blakecallaway.hotelkeys.model.Room;
import com.blakecallaway.hotelkeys.model.RoomId;
import com.blakecallaway.hotelkeys.model.RoomStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryRoomRepositoryTest {

    private static final RoomId A101 = new RoomId("A", 101);
    private static final RoomId A102 = new RoomId("A", 102);
    private static final RoomId B101 = new RoomId("B", 101);

    private InMemoryRoomRepository repo;

    @BeforeEach
    void setUp() {
        repo = new InMemoryRoomRepository();
    }

    @Test
    void saveThenFindByIdReturnsRoom() {
        repo.save(new Room(A101, 1, "Single"));
        assertTrue(repo.findById(A101).isPresent());
    }

    @Test
    void findByIdReturnsEmptyForUnknownRoom() {
        assertTrue(repo.findById(new RoomId("A", 999)).isEmpty());
    }

    @Test
    void findAllReturnsEverySavedRoom() {
        repo.save(new Room(A101, 1, "Single"));
        repo.save(new Room(A102, 1, "Double"));
        assertEquals(2, repo.findAll().size());
    }

    @Test
    void sameRoomNumberInDifferentBuildingsIsStoredSeparately() {
        repo.save(new Room(A101, 1, "Single"));
        repo.save(new Room(B101, 1, "Double"));

        assertEquals(2, repo.findAll().size());
        assertEquals("Single", repo.findById(A101).orElseThrow().getType());
        assertEquals("Double", repo.findById(B101).orElseThrow().getType());
    }

    @Test
    void findByBuildingReturnsOnlyThatBuildingsRoomsInRoomOrder() {
        repo.save(new Room(A102, 1, "Double"));
        repo.save(new Room(B101, 1, "Single"));
        repo.save(new Room(A101, 1, "Single"));

        List<Room> rooms = repo.findByBuilding("A");

        assertEquals(2, rooms.size());
        assertEquals(A101, rooms.get(0).getId());
        assertEquals(A102, rooms.get(1).getId());
    }

    @Test
    void findByBuildingIgnoresCaseAndSpaces() {
        repo.save(new Room(A101, 1, "Single"));
        assertEquals(1, repo.findByBuilding(" a ").size());
    }

    @Test
    void findByBuildingReturnsEmptyForUnknownBuilding() {
        repo.save(new Room(A101, 1, "Single"));
        assertTrue(repo.findByBuilding("Z").isEmpty());
    }

    @Test
    void savingSameRoomTwiceUpdatesInsteadOfDuplicating() {
        Room room = new Room(A101, 1, "Single");
        repo.save(room);
        room.setStatus(RoomStatus.OCCUPIED);
        repo.save(room);

        assertEquals(1, repo.findAll().size());
        assertEquals(RoomStatus.OCCUPIED, repo.findById(A101).orElseThrow().getStatus());
    }

    @Test
    void newRoomStartsAvailable() {
        assertEquals(RoomStatus.AVAILABLE, new Room(A101, 1, "Single").getStatus());
    }
}