package com.kozel.auth.service.impl;

import com.kozel.auth.data.DataMapper;
import com.kozel.auth.data.entity.User;
import com.kozel.auth.data.repository.UserRepository;
import com.kozel.auth.service.AuthService;
import com.kozel.auth.service.dto.JwtResponseDto;
import com.kozel.auth.service.dto.UserLoginDto;
import com.kozel.auth.util.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserRepository userRepository;
    private final DataMapper mapper;

    public JwtResponseDto authenticate(UserLoginDto loginDto) {
        log.info("Attempting to authenticate user: {}", loginDto.getLogin());

        User user = userRepository.findByLogin(loginDto.getLogin())
                .orElseThrow(() ->
                    new UsernameNotFoundException("User not found with login: " + loginDto.getLogin())
                );

        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                loginDto.getLogin(),
                loginDto.getPassword()
        );
        Authentication authentication = authenticationManager.authenticate(authToken);

        SecurityContextHolder.getContext().setAuthentication(authentication);

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String jwt = jwtTokenProvider.generateToken(userDetails);

        log.info("User {} successfully authenticated.", loginDto.getLogin());

        return mapper.toJwtResponseDto(jwt, user);
    }
}
