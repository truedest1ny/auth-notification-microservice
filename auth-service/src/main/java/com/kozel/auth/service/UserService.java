package com.kozel.auth.service;

import com.kozel.auth.service.dto.UserCreateDto;
import com.kozel.auth.service.dto.UserDto;
import com.kozel.auth.service.dto.UserUpdateDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    UserDto create(UserCreateDto createDto);
    UserDto update(Long id, UserUpdateDto updateDto);
    void delete(Long id);
    Page<UserDto> findAll(Pageable pageable);
    UserDto findById(Long id);
    UserDto updateByLogin(String login, UserUpdateDto updateDto);
    void deleteByLogin(String login);
    UserDto findByLogin(String login);
}
