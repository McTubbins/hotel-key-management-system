package com.blakecallaway.hotelkeys.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KeyCardTest {

    private static final RoomId R101 = new RoomId("MAIN", 101);

    @Test
    void newKeyIsActive() {
        assertEquals(KeyStatus.ACTIVE, new KeyCard(R101).getStatus());
    }

    @Test
    void twoKeysGetDifferentCodes() {
        assertNotEquals(new KeyCard(R101).getKeyCode(), new KeyCard(R101).getKeyCode());
    }

    @Test
    void newKeyRemembersItsRoom() {
        assertEquals(R101, new KeyCard(R101).getRoomId());
    }

    @Test
    void keyWithoutRoomIsRejected() {
        assertThrows(NullPointerException.class, () -> new KeyCard(null));
    }

    @Test
    void keyStoresItsLabel() {
        assertEquals("Father", new KeyCard(R101, "  Father ").getLabel());
    }

    @Test
    void blankOrMissingLabelIsStoredAsNull() {
        assertNull(new KeyCard(R101).getLabel());
        assertNull(new KeyCard(R101, "   ").getLabel());
    }
}