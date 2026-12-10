package com.blakecallaway.hotelkeys.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class StayTest {
    private Guest guest;
    private Stay stay;
    private static final RoomId R101 = new RoomId("MAIN", 101);

    @BeforeEach
    void setUp() {
        guest = new Guest(1, "Mike Jordan", "555-5555", "mj@gmail.com");
        stay = new Stay(1, guest, R101, LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 4));
    }

    @Test
    void newStayIsActive() {
        assertTrue(stay.isActive());
        assertNull(stay.getCheckOut());
    }

    @Test
    void settingCheckOutMakesStayInactive() {
        stay.setCheckOut(LocalDate.of(2026, 12, 3));
        assertFalse(stay.isActive());
    }

    @Test
    void stayIsNotOverdueBeforeOrOnExpectedCheckOut() {
        assertFalse(stay.isOverdue(LocalDate.of(2026, 12, 3)));
        assertFalse(stay.isOverdue(LocalDate.of(2026, 12, 4)));
    }

    @Test
    void stayIsOverdueAfterExpectedCheckOut() {
        assertTrue(stay.isOverdue(LocalDate.of(2026, 12 ,5)));
    }

    @Test
    void checkedOutStayIsNeverOverdue() {
        stay.setCheckOut(LocalDate.of(2026, 12 ,3));
        assertFalse(stay.isOverdue(LocalDate.of(2026, 12, 10)));
    }

    @Test
    void staysWithSameIdAreEqual() {
        Stay same = new Stay(1, guest, new RoomId("MAIN", 202), LocalDate.of(2026, 12, 9), LocalDate.of(2026, 12, 11));
        assertEquals(stay, same);
    }

    @Test
    void staysWithDifferentIdsAreNotEqual() {
        Stay other = new Stay(2, guest, R101, LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 4));
        assertNotEquals(stay, other);
    }

    @Test
    void stayRemembersItsRoom() {
        assertEquals(R101, stay.getRoomId());
    }
}