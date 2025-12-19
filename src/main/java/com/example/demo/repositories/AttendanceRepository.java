package com.example.demo.repositories;

import com.example.demo.models.Attendance;
import com.example.demo.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    // Fetches all records for a specific student to show their history
    List<Attendance> findByStudentOrderByDateDesc(User student);
}