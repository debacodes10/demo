package com.example.demo.service;

import com.example.demo.models.QrToken;
import com.example.demo.models.User;
import com.example.demo.repositories.QrTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class QrService {

    @Autowired
    private QrTokenRepository qrTokenRepository;

    public String generateToken(User student) {
        String token = UUID.randomUUID().toString();
        QrToken qrToken = new QrToken();
        qrToken.setTokenValue(token);
        qrToken.setStudent(student);
        qrToken.setExpiryTime(LocalDateTime.now().plusSeconds(30)); // The 30s window
        qrToken.setUsed(false);
        
        qrTokenRepository.save(qrToken);
        return token;
    }

    public boolean isTokenValid(String tokenValue) {
        return qrTokenRepository.findByTokenValue(tokenValue)
                .map(token -> !token.isUsed() && token.getExpiryTime().isAfter(LocalDateTime.now()))
                .orElse(false);
    }
}