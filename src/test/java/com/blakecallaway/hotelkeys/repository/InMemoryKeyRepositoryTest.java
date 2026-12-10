package com.blakecallaway.hotelkeys.repository;

import com.blakecallaway.hotelkeys.model.KeyCard;
import com.blakecallaway.hotelkeys.model.RoomId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryKeyRepositoryTest {

    private static final RoomId A101 = new RoomId("A", 101);
    private static final RoomId A102 = new RoomId("A", 102);
    private static final RoomId B101 = new RoomId("B", 101);

    private InMemoryKeyRepository repo;

    @BeforeEach
    void setUp() {
        repo = new InMemoryKeyRepository();
    }

    @Test
    void saveThenFindByCodeReturnKey() {
        KeyCard key = new KeyCard(A101);
        repo.save(key);
        assertEquals(key, repo.findByCode(key.getKeyCode()).orElseThrow());
    }

    @Test
    void findByCodeReturnsEmptyForUnknownCode() {
        assertTrue(repo.findByCode("NOPE").isEmpty());
    }

    @Test
    void findByRoomReturnsOnlyThatRoomsKeys() {
        repo.save(new KeyCard(A101));
        repo.save(new KeyCard(A101));
        repo.save(new KeyCard(A102));
        assertEquals(2, repo.findByRoom(A101).size());
        assertEquals(1, repo.findByRoom(A102).size());
    }

    @Test
    void findByRoomSeparatesSameNumberInDifferentBuildings() {
        repo.save(new KeyCard(A101));
        repo.save(new KeyCard(B101));
        assertEquals(1, repo.findByRoom(A101).size());
        assertEquals(1, repo.findByRoom(B101).size());
    }

    @Test
    void findByRoomFindsKeysUsingAnEqualButSeparateRoomId() {
        repo.save(new KeyCard(new RoomId("A", 101)));
        assertEquals(1, repo.findByRoom(new RoomId("a", 101)).size());
    }

    @Test
    void findByRoomReturnsEmptyForRoomWithNoKeys() {
        repo.save(new KeyCard(A101));
        assertTrue(repo.findByRoom(A102).isEmpty());
    }

    @Test
    void savingSameKeyTwiceDoesNotDuplicateIt() {
        KeyCard key = new KeyCard(A101);
        repo.save(key);
        repo.save(key);
        assertEquals(1, repo.findAll().size());
    }
}