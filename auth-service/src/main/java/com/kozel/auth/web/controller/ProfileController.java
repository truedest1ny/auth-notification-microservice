package com.kozel.auth.web.controller;

import com.kozel.auth.service.UserService;
import com.kozel.auth.service.dto.UserDto;
import com.kozel.auth.service.dto.UserUpdateDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/profile")
@PreAuthorize("isAuthenticated()")
@RequiredArgsConstructor
@Slf4j
public class ProfileController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<UserDto> getProfile(Authentication authentication) {
        log.info("Fetching profile for user: {}", authentication.getName());
        UserDto user = userService.findByLogin(authentication.getName());
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @PutMapping
    public ResponseEntity<UserDto> updateProfile(Authentication authentication,
                                                   @Valid @RequestBody UserUpdateDto updateDto) {
        log.info("Updating profile for user: {}", authentication.getName());
        UserDto updatedUser = userService.updateByLogin(authentication.getName(), updateDto);
        return new ResponseEntity<>(updatedUser, HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteProfile(Authentication authentication) {
        log.info("Deleting profile for user: {}", authentication.getName());
        userService.deleteByLogin(authentication.getName());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
