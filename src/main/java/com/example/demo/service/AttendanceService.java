package com.example.demo.service;

import com.example.demo.models.*;
import com.example.demo.repositories.*;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
@Transactional
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;
    
    @Autowired
    private SessionRepository sessionRepository;

    public void markAttendance(User student) {
        // Find which class is happening right now
        Session currentSession = sessionRepository.findCurrentSession(LocalTime.now())
                .orElseThrow(() -> new RuntimeException("No active session found at this time"));

        Attendance attendance = new Attendance();
        attendance.setStudent(student);
        attendance.setSession(currentSession);
        attendance.setDate(LocalDate.now());
        attendance.setStatus("PRESENT");
        attendance.setMarkedAt(LocalDateTime.now());

        attendanceRepository.save(attendance);
    }

    public List<Attendance> getStudentHistory(User student) {
        return attendanceRepository.findByStudentOrderByDateDesc(student);
    }
}