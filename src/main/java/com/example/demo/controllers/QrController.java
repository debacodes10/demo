package com.example.demo.controllers;

import com.example.demo.models.User;
import com.example.demo.service.QrService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/qr")
@CrossOrigin(origins = "http://localhost:3000")
public class QrController {

    @Autowired
    private QrService qrService;

    @PostMapping("/generate")
    public String generate(@RequestBody Map<String, Long> payload) {
        Long userId = payload.get("id");
        User student = new User();
        student.setId(userId); 
        return qrService.generateToken(student);
    }
}