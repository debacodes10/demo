package com.example.demo.service;

import com.example.demo.models.User;
import com.example.demo.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public Optional<User> login(String regNum, String password) {
        return userRepository.findByRegistrationNumber(regNum)
                .filter(user -> user.getPassword().equals(password)); 
                // Note: In production, use passwordEncoder.matches(password, user.getPassword())
    }
}