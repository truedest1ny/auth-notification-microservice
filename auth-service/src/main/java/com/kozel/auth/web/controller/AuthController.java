package com.kozel.auth.web.controller;

import com.kozel.auth.service.AuthService;
import com.kozel.auth.service.UserService;
import com.kozel.auth.service.dto.JwtResponseDto;
import com.kozel.auth.service.dto.UserCreateDto;
import com.kozel.auth.service.dto.UserDto;
import com.kozel.auth.service.dto.UserLoginDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<JwtResponseDto> authenticateUser(@RequestBody UserLoginDto loginDto) {
        JwtResponseDto jwtResponse = authService.authenticate(loginDto);
        return new ResponseEntity<>(jwtResponse, HttpStatus.OK);
    }

    @PostMapping("/register")
    public ResponseEntity<UserDto> registerUser(@RequestBody UserCreateDto createDto) {
            UserDto newUser = userService.create(createDto);
            return new ResponseEntity<>(newUser, HttpStatus.CREATED);
    }
}
