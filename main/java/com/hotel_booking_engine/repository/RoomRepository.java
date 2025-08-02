package com.hotel_booking_engine.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.hotel_booking_engine.models.Room;

public interface RoomRepository extends CrudRepository<Room, Long> {
    Optional<Room> findByRoomNumber(String roomNumber);
    @Query("SELECT r FROM Room r WHERE r.available = true")
    List<Room> findAvailableRoomsBetweenDates(LocalDate checkIn, LocalDate checkOut);

}

