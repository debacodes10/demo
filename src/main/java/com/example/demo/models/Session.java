package com.example.demo.models;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalTime;

@Entity
@Table(name = "sessions")
@Data
public class Session {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sessionName; // e.g., "Morning", "After Lunch"
    private LocalTime startTime;
    private LocalTime endTime;
    private String room;        // e.g., "Venue 1"
}