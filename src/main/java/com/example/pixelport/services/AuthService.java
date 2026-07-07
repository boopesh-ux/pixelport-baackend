package com.example.pixelport.services;

import com.example.pixelport.dto.*;
import com.example.pixelport.entity.SystemUser;
import com.example.pixelport.repository.SystemUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private SystemUserRepository userRepository;

    @Autowired
    private JwtService jwtService;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthResponseDto login(AuthRequestDto dto) {
        SystemUser user = userRepository.findByUsername(dto.getUsername())
                .orElseThrow(() ->
                        new RuntimeException("Invalid username or password"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid username or password");
        }

        String token = jwtService.generateToken(
                user.getUsername(),
                user.getRole());

        return new AuthResponseDto(
                token,
                user.getUsername(),
                user.getRole(),
                user.getId());
    }

    public void register(RegisterDto dto) {
        if (userRepository.findByUsername(dto.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        SystemUser user = SystemUser.builder()
                .username(dto.getUsername())
                .passwordHash(passwordEncoder.encode(dto.getPassword()))
                // if email not provided -> save null
                .email(dto.getEmail() == null || dto.getEmail().isBlank()
                        ? null
                        : dto.getEmail())
                .role(dto.getRole())
                .build();
        userRepository.save(user);
    }

}