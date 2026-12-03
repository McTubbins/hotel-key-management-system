package com.blakecallaway.hotelkeys.repository;

import com.blakecallaway.hotelkeys.model.Guest;
import com.blakecallaway.hotelkeys.model.Stay;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryStayRepositoryTest {
    private InMemoryStayRepository repo;
    private Guest guest;
    private LocalDate today;

    @BeforeEach
    void setUp() {
        repo = new InMemoryStayRepository();
        guest = new Guest (1, "Mike Jordan", "555-5555", "mj@gmail.com");
        today = LocalDate.of(2026, 12, 1);
    }

    @Test
    void saveThenFindByIdReturnsStay() {
        Stay stay = new Stay (1, guest, 101, today, today.plusDays(3));
        repo.save(stay);
        assertEquals(stay, repo.findById(1).orElseThrow());
    }

    @Test
    void findByIdReturnsEmptyForUnknownId() {
        assertTrue(repo.findById(99).isEmpty());
    }

    @Test
    void findByRoomReturnsOnlyThatRoomsStays() {
        repo.save(new Stay(1, guest, 101, today, today.plusDays(3)));
        repo.save(new Stay(2, guest, 101, today.plusDays(10), today.plusDays(12)));
        repo.save(new Stay(3, guest, 102, today, today.plusDays(2)));
        assertEquals(2, repo.findByRoom(101).size());
        assertEquals(1, repo.findByRoom(102).size());
    }

    @Test
    void updatingStayCheckOutIsVisibleAfterSave() {
        Stay stay = new Stay(1, guest, 101, today, today.plusDays(3));
        repo.save(stay);

        stay.setCheckOut(LocalDate.now().plusDays(2));
        repo.save(stay);

        assertNotNull(repo.findById(1).orElseThrow().getCheckOut());
        assertEquals(1, repo.findAll().size());
    }
}