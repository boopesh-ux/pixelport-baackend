package com.example.pixelport.controller;

import com.example.pixelport.dto.*;
import com.example.pixelport.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public AuthResponseDto login(@RequestBody AuthRequestDto dto) {
        return authService.login(dto);
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterDto dto) {
        authService.register(dto);
        return "User registered successfully";
    }

}
