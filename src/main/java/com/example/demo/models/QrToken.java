package com.example.demo.models;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "qr_vault")
@Data
public class QrToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String tokenValue; // The unique string inside the QR

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private User student;

    private LocalDateTime expiryTime; // Set to (currentTime + 30 seconds)
    
    private boolean isUsed = false; // Prevents re-scanning the same 30s window
}