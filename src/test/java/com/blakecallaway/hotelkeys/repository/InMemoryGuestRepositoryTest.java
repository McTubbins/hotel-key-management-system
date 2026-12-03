package com.blakecallaway.hotelkeys.repository;

import com.blakecallaway.hotelkeys.model.Guest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryGuestRepositoryTest {
    private InMemoryGuestRepository repo;

    @BeforeEach
    void setUp() {
        repo = new InMemoryGuestRepository();
    }

    @Test
    void saveThenFindByIdReturnsGuest() {
        Guest guest = new Guest(1, "Mike Jordan", "555-5555", "mj@gmail.com");
        repo.save(guest);
        assertEquals(guest, repo.findById(1).orElseThrow());
    }

    @Test
    void findByIdReturnsEmptyForUnknownId() {
        assertTrue(repo.findById(99).isEmpty());
    }

    @Test
    void findAllReturnsEverySavedGuest(){
        repo.save(new Guest(1, "Mike Jordan", "555-5555", "mj@gmail.com"));
        repo.save(new Guest(2, "Scottie Pippen", "333-3333", "scottiep@hotmail.com"));
        assertEquals(2, repo.findAll().size());
    }

    @Test
    void savingSameIdTwiceUpdatesInsteadOfDuplicating() {
        repo.save(new Guest(1, "Mike Jordan", "555-5555", "mj@gmail.com"));
        repo.save(new Guest(1, "Michael Jordan", "555-5555", "mj@gmail.com"));
        assertEquals(1, repo.findAll().size());
        assertEquals("Michael Jordan", repo.findById(1).orElseThrow().getName());
    }
}