package com.pradeep.student_Management_System.controller;

import com.pradeep.student_Management_System.dto.AuthRequest;
import com.pradeep.student_Management_System.dto.AuthResponse;
import com.pradeep.student_Management_System.service.SecurityService;
import com.pradeep.students_common.common.StudentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private SecurityService securityService;

    @PostMapping("/register")
    public ResponseEntity<StudentResponse> register(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(new StudentResponse("Id created Successfull", HttpStatus.OK,securityService.register(request)));
    }

    @PostMapping("/login")
    public ResponseEntity<StudentResponse> login(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(new StudentResponse("Login Successfull", HttpStatus.OK,securityService.authenticate(request)));
    }
}

