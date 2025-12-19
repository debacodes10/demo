package com.example.demo.repositories;

import com.example.demo.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Finds the user by Registration Number (e.g., RA2311026020180) for Login
    Optional<User> findByRegistrationNumber(String registrationNumber);
}