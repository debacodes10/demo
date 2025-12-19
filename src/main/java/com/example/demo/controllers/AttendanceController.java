package com.example.demo.controllers;

import com.example.demo.models.Attendance;
import com.example.demo.models.User;
import com.example.demo.models.QrToken; // Add this import
import com.example.demo.service.AttendanceService;
import com.example.demo.service.QrService;
import com.example.demo.repositories.QrTokenRepository; // Add this import
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin(origins = "http://localhost:3000")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private QrService qrService;

    @Autowired
    private QrTokenRepository qrTokenRepository; // Inject this to link token to User

    @PostMapping("/verify")
    public ResponseEntity<String> verifyAndMark(@RequestBody Map<String, Object> data) {
        String tokenValue = (String) data.get("token");

        // 1. Find the token in the database
        return qrTokenRepository.findByTokenValue(tokenValue)
            .map(qrToken -> {
                // 2. Validate token (not used and not expired)
                if (qrToken.isUsed() || qrToken.getExpiryTime().isBefore(LocalDateTime.now())) {
                    return ResponseEntity.status(400).body("QR Code Expired or Already Used");
                }

                // 3. EXECUTE THE UPDATE: Get the student from the token and mark present
                try {
                    attendanceService.markAttendance(qrToken.getStudent());
                } catch (RuntimeException e) {
                    return ResponseEntity.status(400).body(e.getMessage());
                }

                // 4. SECURITY: Mark token as used so it can't be scanned again
                qrToken.setUsed(true);
                qrTokenRepository.save(qrToken);

                return ResponseEntity.ok("Attendance Marked Successfully for " + qrToken.getStudent().getFullName());
            })
            .orElse(ResponseEntity.status(404).body("Invalid QR Code"));
    }

    @GetMapping("/history/{id}")
    public List<Attendance> getHistory(@PathVariable Long id) {
        User student = new User();
        student.setId(id);
        return attendanceService.getStudentHistory(student);
    }
}