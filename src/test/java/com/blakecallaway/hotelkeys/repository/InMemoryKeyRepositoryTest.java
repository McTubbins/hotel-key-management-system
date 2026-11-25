package com.blakecallaway.hotelkeys.repository;

import com.blakecallaway.hotelkeys.model.KeyCard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryKeyRepositoryTest {

    private InMemoryKeyRepository repo;

    @BeforeEach
    void setUp() {
        repo = new InMemoryKeyRepository();
    }

    @Test
    void saveThenFindByCodeReturnKey() {
        KeyCard key = new KeyCard(101);
        repo.save(key);
        assertEquals(key, repo.findByCode(key.getKeyCode()).orElseThrow());
    }

    @Test
    void findByCodeReturnsEmptyForUnknownCode() {
        assertTrue(repo.findByCode("NOPE").isEmpty());
    }

    @Test
    void findByRoomReturnsOnlyThatRoomsKeys() {
        repo.save(new KeyCard(101));
        repo.save(new KeyCard(101));
        repo.save(new KeyCard(102));
        assertEquals(2, repo.findByRoom(101).size());
        assertEquals(1, repo.findByRoom(102).size());
    }

    @Test
    void savingSameKeyTwiceDoesNotDuplicateIt() {
        KeyCard key = new KeyCard(101);
        repo.save(key);
        repo.save(key);
        assertEquals(1, repo.findAll().size());
    }
}