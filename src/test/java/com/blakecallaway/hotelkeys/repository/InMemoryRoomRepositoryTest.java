package com.blakecallaway.hotelkeys.repository;

import com.blakecallaway.hotelkeys.model.Room;
import com.blakecallaway.hotelkeys.model.RoomStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryRoomRepositoryTest {

    private InMemoryRoomRepository repo;

    @BeforeEach
    void setUp() {
        repo = new InMemoryRoomRepository();
    }

    @Test
    void saveThenFindByNumberReturnsRoom() {
        repo.save(new Room(101, 1, "Single"));
        assertTrue(repo.findByNumber(101).isPresent());
    }

    @Test
    void findByNumberReturnsEmptyForUnknownRoom() {
        assertTrue(repo.findByNumber(999).isEmpty());
    }

    @Test
    void findAllReturnsEverySavedRoom() {
        repo.save(new Room(101, 1, "Single"));
        repo.save(new Room(102, 1, "Double"));
        assertEquals(2, repo.findAll().size());
    }

    @Test
    void newRoomStartsAvailable() {
        assertEquals(RoomStatus.AVAILABLE, new Room(101, 1, "Single").getStatus());
    }
}