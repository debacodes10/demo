package com.example.demo.repositories;

import com.example.demo.models.QrToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface QrTokenRepository extends JpaRepository<QrToken, Long> {
    // Used to verify the scanned QR code value
    Optional<QrToken> findByTokenValue(String tokenValue);
    
    // Cleanup: Remove tokens that are older than the current time
    void deleteByExpiryTimeBefore(java.time.LocalDateTime now);
}