package com.example.parkingbackend.controller;

import com.example.parkingbackend.dto.LoginRequest;
import com.example.parkingbackend.dto.UserDto;
import com.example.parkingbackend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<UserDto> login(@RequestBody LoginRequest request) {
        var user = userService.login(request);
        return ResponseEntity.ok(UserDto.from(user));
    }
}
