package com.hotel_booking_engine.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.hotel_booking_engine.models.Booking;
import com.hotel_booking_engine.models.Room;
import com.hotel_booking_engine.models.User;
import com.hotel_booking_engine.repository.BookingRepository;
import com.hotel_booking_engine.repository.RoomRepository;
import com.hotel_booking_engine.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;
    private final PaymentService paymentService;
    
    public BookingService(BookingRepository bookingRepository,
            RoomRepository roomRepository,
            UserRepository userRepository,
            PaymentService paymentService) {
this.bookingRepository = bookingRepository;
this.roomRepository = roomRepository;
this.userRepository = userRepository;
this.paymentService = paymentService;
}

    public boolean isRoomAvailable(Room room, LocalDate checkIn, LocalDate checkOut) {
        List<Booking> bookings = bookingRepository
                .findByRoomAndCheckInLessThanEqualAndCheckOutGreaterThanEqual(room, checkOut, checkIn);
        return bookings.isEmpty() && room.available();
    }

    public ResponseEntity<String> makeBooking(Booking booking) {
        Room room = roomRepository.findById(booking.getRoom().getId())
                .orElseThrow(() -> new RuntimeException("Room not found"));

        User user = userRepository.findById(booking.getCustomer().getId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!isRoomAvailable(room, booking.getCheckIn(), booking.getCheckOut())) {
            return ResponseEntity.badRequest().body("Room is not available");
        }

        long nights = ChronoUnit.DAYS.between(booking.getCheckIn(), booking.getCheckOut());
        double basePrice = room.getPricePerNight() * nights;
        double discount = room.getDiscountPercentage() / 100.0;
        double finalPrice = basePrice - (basePrice * discount);

        boolean paymentSuccess = paymentService.processPayment(user, finalPrice, booking.getPaymentMethod());
        if (!paymentSuccess) return ResponseEntity.badRequest().body("Payment failed");

        booking.setTotalPrice(finalPrice);
        booking.setRoom(room);
        booking.setCustomer(user);
        bookingRepository.save(booking);

        return ResponseEntity.ok("Booking successful");
    }
}
