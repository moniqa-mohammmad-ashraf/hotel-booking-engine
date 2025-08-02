package com.hotel_booking_engine.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hotel_booking_engine.models.User;
import com.hotel_booking_engine.repository.UserRepository;

@Service
public class PaymentService {

    private final UserRepository userRepository;

    @Autowired
    public PaymentService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean processPayment(User user, double amount, String method) {
        if ("ACCOUNT".equalsIgnoreCase(method)) {
            if (user.getAccountBalance() >= amount) {
                user.setAccountBalance(user.getAccountBalance() - amount);
                userRepository.save(user);
                return true;
            }
            return false;
        }
        return true; 
    }
}
