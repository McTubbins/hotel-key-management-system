package com.blakecallaway.hotelkeys.service;

import com.blakecallaway.hotelkeys.model.KeyCard;
import com.blakecallaway.hotelkeys.model.KeyStatus;
import com.blakecallaway.hotelkeys.model.Room;
import com.blakecallaway.hotelkeys.model.RoomStatus;
import com.blakecallaway.hotelkeys.model.Stay;
import com.blakecallaway.hotelkeys.repository.InMemoryGuestRepository;
import com.blakecallaway.hotelkeys.repository.InMemoryKeyRepository;
import com.blakecallaway.hotelkeys.repository.InMemoryRoomRepository;
import com.blakecallaway.hotelkeys.repository.InMemoryStayRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StayServiceTest {
    private InMemoryGuestRepository guestRepo;
    private InMemoryStayRepository stayRepo;
    private InMemoryRoomRepository roomRepo;
    private InMemoryKeyRepository keyRepo;
    private KeyService keyService;
    private StayService service;
    private LocalDate checkOutDate;

    @BeforeEach
    void setUp() {
        guestRepo = new InMemoryGuestRepository();
        stayRepo = new InMemoryStayRepository();
        roomRepo = new InMemoryRoomRepository();
        keyRepo = new InMemoryKeyRepository();
        keyService = new KeyService(roomRepo, keyRepo);
        service = new StayService(guestRepo, stayRepo, roomRepo, keyService);

        roomRepo.save(new Room(101, 1," Single"));
        roomRepo.save(new Room(102, 1, "Double"));

        Room maintenanceRoom = new Room(103, 1, "Suite");
        maintenanceRoom.setStatus(RoomStatus.MAINTENANCE);
        roomRepo.save(maintenanceRoom);

        checkOutDate = LocalDate.now().plusDays(3);
    }

    //Successful Check-in

    @Test
    void checkInCreatesStayForGuestAndRoom() {
        Stay stay = service.checkIn("Mike Jordan", "555-5555", "mj@gmail.com", 101, checkOutDate);

        assertEquals("Mike Jordan", stay.getGuest().getName());
        assertEquals(101, stay.getRoomNumber());
        assertTrue(stay.isActive());
    }

    @Test
    void checkInStoresExpectedCheckOutDate() {
        Stay stay = service.checkIn("Mike Jordan", "555-5555", "mj@gmail.com", 101, checkOutDate);

        assertEquals(checkOutDate, stay.getExpectedCheckOut());
        assertEquals(LocalDate.now(), stay.getCheckIn());
    }

    @Test
    void checkInMarksRoomOccupied() {
        service.checkIn("Mike Jordan", "555-5555", "mj@gmail.com", 101, checkOutDate);

        assertEquals(RoomStatus.OCCUPIED, roomRepo.findByNumber(101).orElseThrow().getStatus());
    }

    @Test
    void checkInIssuesAnActiveKeyForTheRoom() {
        service.checkIn("Mike Jordan", "555-5555", "mj@gmail.com", 101, checkOutDate);

        List<KeyCard> keys = keyService.getKeysForRoom(101);
        assertEquals(1, keys.size());
        assertEquals(KeyStatus.ACTIVE, keys.get(0).getStatus());
    }

    @Test
    void checkInSavesGuestAndStayInRepositories() {
        Stay stay = service.checkIn("Mike Jordan", "555-5555", "mj@gmail.com", 101, checkOutDate);

        assertTrue(guestRepo.findById(stay.getGuest().getId()).isPresent());
        assertTrue(stayRepo.findById(stay.getId()).isPresent());
        assertEquals(1, stayRepo.findByRoom(101).size());
    }

    @Test
    void checkInTrimsGuestName() {
        Stay stay = service.checkIn("       Mike Jordan        ", "555-5555", "mj@gmail.com", 101, checkOutDate);

        assertEquals("Mike Jordan", stay.getGuest().getName());
    }

    @Test
    void differentCheckInsGetDifferentGuestAndStayIds() {
        Stay first = service.checkIn("Mike Jordan", "555-5555", "mj@gmail.com", 101, checkOutDate);
        Stay second = service.checkIn("Kobe Bryant", "999-9999", "kb@gmail.com", 102, checkOutDate);

        assertNotEquals(first.getId(), second.getId());
        assertNotEquals(first.getGuest().getId(), second.getGuest().getId());
    }

    //Validation Failures

    @Test
    void blankNameThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.checkIn(null, "555-5555", "mj@gmail.com", 101, checkOutDate));
    }

    @Test
    void nullNameThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.checkIn(null, "555-5555", "mj@gmail.com", 101, checkOutDate));
    }

    @Test
    void nullCheckOutDateThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.checkIn("Mike Jordan", "555-5555", "mj@gmail.com", 101, null));
    }

    @Test
    void checkOutDateTodayOrEarlierThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.checkIn("Mike Jordan", "555-5555", "mj@gmail.com", 101, LocalDate.now()));
        assertThrows(IllegalArgumentException.class, () -> service.checkIn("Mike Jordan", "555-5555", "mj@gmail.com", 101, LocalDate.now().minusDays(1)));
    }

    @Test
    void unknownRoomThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.checkIn("Mike Jordan", "555-5555", "mj@gmail.com", 999, checkOutDate));
    }

    @Test
    void occupiedRoomThrows() {
        service.checkIn("Mike Jordan", "555-5555", "mj@gmail.com", 101, checkOutDate);

        assertThrows(IllegalStateException.class, () -> service.checkIn("Kobe Bryant", "999-9999", "kb@gmail.com", 101, checkOutDate));
    }

    @Test
    void maintenanceRoomThrows() {
        assertThrows(IllegalStateException.class, () -> service.checkIn("Mike Jordan", "555-5555", "mj@gmail.com", 103, checkOutDate));
    }

    //Failed check-ins

    @Test
    void failedCheckInForMaintenanceRoomChangesNothing() {
        assertThrows(IllegalStateException.class, () -> service.checkIn("Mike Jordan", "555-5555", "mj@gmail.com", 103, checkOutDate));

        assertEquals(RoomStatus.MAINTENANCE, roomRepo.findByNumber(103).orElseThrow().getStatus());
        assertTrue(guestRepo.findAll().isEmpty());
        assertTrue(stayRepo.findAll().isEmpty());
        assertTrue(keyRepo.findAll().isEmpty());
    }

    @Test
    void failedCheckInForBadDateChangesNothing() {
        assertThrows(IllegalArgumentException.class, () -> service.checkIn("Mike Jordan", "555-5555", "mj@gmail.com", 101, LocalDate.now()));

        assertEquals(RoomStatus.AVAILABLE, roomRepo.findByNumber(101).orElseThrow().getStatus());
        assertTrue(guestRepo.findAll().isEmpty());
        assertTrue(stayRepo.findAll().isEmpty());
        assertTrue(keyRepo.findAll().isEmpty());
    }

    @Test
    void failedCheckInForBlankNameChangesNothing() {
        assertThrows(IllegalArgumentException.class, () -> service.checkIn("", "555-5555", "mj@gmail.com", 101, checkOutDate));

        assertEquals(RoomStatus.AVAILABLE, roomRepo.findByNumber(101).orElseThrow().getStatus());
        assertTrue(guestRepo.findAll().isEmpty());
        assertTrue(stayRepo.findAll().isEmpty());
        assertTrue(keyRepo.findAll().isEmpty());
    }
}