package com.kozel.auth.service;

import com.kozel.auth.service.dto.JwtResponseDto;
import com.kozel.auth.service.dto.UserLoginDto;

public interface AuthService {
    JwtResponseDto authenticate(UserLoginDto loginDto);
}
