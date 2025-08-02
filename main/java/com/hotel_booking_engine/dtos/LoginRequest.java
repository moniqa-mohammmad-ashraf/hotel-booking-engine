package com.hotel_booking_engine.dtos;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}