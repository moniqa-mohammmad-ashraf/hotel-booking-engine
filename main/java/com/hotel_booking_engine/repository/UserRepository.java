package com.hotel_booking_engine.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.hotel_booking_engine.models.User;

public interface UserRepository extends CrudRepository<User, Long> {
    Optional<User> findByUsername(String username);
}