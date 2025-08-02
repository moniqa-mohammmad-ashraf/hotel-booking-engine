package com.hotel_booking_engine.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hotel_booking_engine.models.Booking;
import com.hotel_booking_engine.models.Room;
import com.hotel_booking_engine.repository.RoomRepository;
import com.hotel_booking_engine.service.BookingService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final RoomRepository roomRepository;
    private final BookingService bookingService;

    @Autowired
    public CustomerController(RoomRepository roomRepository, BookingService bookingService) {
        this.roomRepository = roomRepository;
        this.bookingService = bookingService;
    }
    
    @GetMapping("/rooms")
    public ResponseEntity<List<Room>> availableRooms(
        @RequestParam LocalDate checkIn,
        @RequestParam LocalDate checkOut) {

        List<Room> allRooms = StreamSupport
            .stream(roomRepository.findAll().spliterator(), false)
            .collect(Collectors.toList());

        List<Room> available = allRooms.stream()
            .filter(room -> bookingService.isRoomAvailable(room, checkIn, checkOut))
            .collect(Collectors.toList());

        return ResponseEntity.ok(available);
    }


    @PostMapping("/book")
    public ResponseEntity<String> bookRoom(@RequestBody Booking booking) {
        return bookingService.makeBooking(booking);
    }
}
