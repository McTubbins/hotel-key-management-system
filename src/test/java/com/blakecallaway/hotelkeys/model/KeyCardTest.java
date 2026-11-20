package com.blakecallaway.hotelkeys.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KeyCardTest {

    @Test
    void newKeyIsActive() {
        assertEquals(KeyStatus.ACTIVE, new KeyCard(101).getStatus());
    }

    @Test
    void twoKeysGetDifferentCodes() {
        assertNotEquals(new KeyCard(101).getKeyCode(), new KeyCard(101).getKeyCode());
    }
}