package com.hotel_booking_engine.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotel_booking_engine.models.Room;
import com.hotel_booking_engine.repository.RoomRepository;
import com.hotel_booking_engine.service.RoomService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/rooms")
@RequiredArgsConstructor
public class AdminController {

    private final RoomRepository roomRepository;
    private final RoomService roomService;

    @Autowired
    public AdminController(RoomRepository roomRepository,RoomService roomService) {
        this.roomRepository = roomRepository;
        this.roomService = roomService;
    }
    @PostMapping("/add")
    public ResponseEntity<Room> addRoom(@RequestBody Room room) {
    	Room savedRoom = roomService.saveRoom(room);
        return new ResponseEntity<>(savedRoom, HttpStatus.CREATED);
        
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Room> updateRoom(@PathVariable Long id, @RequestBody Room updatedRoom) {
        Room room = roomRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Room not found"));
        
        room.setoccupancyType(updatedRoom.getoccupancyType());
        room.setPricePerNight(updatedRoom.getPricePerNight());
        room.setDiscountPercentage(updatedRoom.getDiscountPercentage());
        room.setDescription(updatedRoom.getDescription());
        room.setIsAvailable(updatedRoom.available());
        
        return ResponseEntity.ok(roomRepository.save(room));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteRoom(@PathVariable Long id) {
        roomRepository.deleteById(id);
        return ResponseEntity.ok("Room deleted");
    }
}

