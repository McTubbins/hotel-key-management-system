package com.blakecallaway.hotelkeys.service;

import com.blakecallaway.hotelkeys.model.RoomStatus;
import com.blakecallaway.hotelkeys.repository.GuestRepository;
import com.blakecallaway.hotelkeys.repository.RoomRepository;
import com.blakecallaway.hotelkeys.repository.StayRepository;
import com.blakecallaway.hotelkeys.model.Guest;
import com.blakecallaway.hotelkeys.model.Stay;
import com.blakecallaway.hotelkeys.model.Room;

import java.time.LocalDate;

public class StayService {
    private final GuestRepository guestRepo;
    private final StayRepository stayRepo;
    private final RoomRepository roomRepo;
    private final KeyService keyService;
    private int nextGuestId = 1;
    private int nextStayId = 1;

    public StayService(GuestRepository guestRepo, StayRepository stayRepo, RoomRepository roomRepo, KeyService keyService) {
        this.guestRepo = guestRepo;
        this.stayRepo = stayRepo;
        this.roomRepo = roomRepo;
        this.keyService = keyService;
    }

    public Stay checkIn(String name, String phone, String email, int roomNumber, LocalDate expectedCheckOut) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Guest name is required");
        }
        if (expectedCheckOut == null) {
            throw new IllegalArgumentException("Expected check-out date is required");
        }
        LocalDate today = LocalDate.now();
        if (!expectedCheckOut.isAfter(today)) {
            throw new IllegalArgumentException("Check-out date must be after today");
        }

        Room room = roomRepo.findByNumber(roomNumber).orElseThrow(() -> new IllegalArgumentException("Room " + roomNumber + " not found"));
        if (room.getStatus() != RoomStatus.AVAILABLE) {
            throw new IllegalStateException("Room " + roomNumber + " is not available");
        }

        keyService.issueKey(roomNumber);

        Guest guest = new Guest(nextGuestId++, name.trim(), phone, email);
        guestRepo.save(guest);

        room.setStatus(RoomStatus.OCCUPIED);
        roomRepo.save(room);

        Stay stay = new Stay(nextStayId++, guest, roomNumber, today, expectedCheckOut);
        stayRepo.save(stay);
        return stay;
    }
}
