package com.example.demo.controllers;

import com.example.demo.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000") // Allows Next.js to connect
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String regNum = credentials.get("registrationNumber");
        String password = credentials.get("password");

        return authService.login(regNum, password)
                .<ResponseEntity<?>>map(user -> ResponseEntity.ok(user)) // Explicitly cast the generic
                .orElse(ResponseEntity.status(401).body("Invalid ID or Password"));
    }
}