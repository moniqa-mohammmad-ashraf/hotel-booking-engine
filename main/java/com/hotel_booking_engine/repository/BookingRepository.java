package com.hotel_booking_engine.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.hotel_booking_engine.models.Booking;
import com.hotel_booking_engine.models.Room;

public interface BookingRepository extends CrudRepository<Booking, Long> {
    List<Booking> findByRoomAndCheckInLessThanEqualAndCheckOutGreaterThanEqual(Room room, LocalDate out, LocalDate in);
}
