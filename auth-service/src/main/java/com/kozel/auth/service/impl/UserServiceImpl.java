package com.kozel.auth.service.impl;

import com.kozel.auth.data.DataMapper;
import com.kozel.auth.data.entity.User;
import com.kozel.auth.data.repository.UserRepository;
import com.kozel.auth.service.NotificationProducer;
import com.kozel.auth.service.UserService;
import com.kozel.auth.service.dto.NotificationDto;
import com.kozel.auth.service.dto.UserCreateDto;
import com.kozel.auth.service.dto.UserDto;
import com.kozel.auth.service.dto.UserUpdateDto;
import com.kozel.auth.service.exception.DataConflictException;
import com.kozel.auth.service.exception.ImmutableFieldException;
import com.kozel.auth.service.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;



@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private static final String USER_EVENT = "User Management Event";

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final NotificationProducer notificationProducer;
    private final DataMapper mapper;

    @Override
    public UserDto create(UserCreateDto createDto) {
        log.info("Registering new user with login: {}", createDto.getLogin());

        if (userRepository.findByLogin(createDto.getLogin()).isPresent()) {
            throw new DataConflictException("Login is already exists.");
        }

        User user = mapper.toEntity(createDto);
        user.setPassword(passwordEncoder.encode(createDto.getPassword()));
        user.setRole(User.Role.USER);

        User savedUser = userRepository.save(user);

        sendNotificationToBroker(
                "New user created", savedUser);

        log.info("User with login '{}' successfully created.", savedUser.getLogin());
        return mapper.toDto(savedUser);
    }



    @Override
    public UserDto update(Long id, UserUpdateDto updateDto) {
        log.info("Attempting to update user with ID: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + id));

        if (user.getRole().equals(User.Role.ADMIN) && updateDto.getRole() != null &&
                updateDto.getRole().equals(UserUpdateDto.Role.USER)) {
            throw new ImmutableFieldException("An admin user cannot be demoted to a regular user.");
        }

        mapper.toEntity(updateDto, user);
        User updatedUser = userRepository.save(user);

        sendNotificationToBroker(
                "User updated", user);

        log.info("User with ID {} successfully updated.", updatedUser.getId());
        return mapper.toDto(updatedUser);
    }

    @Override
    public void delete(Long id) {
        log.info("Attempting to delete user with ID: {}", id);

        User userToDelete = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + id));

        userRepository.delete(userToDelete);

        sendNotificationToBroker(
                "User deleted", userToDelete);
        log.info("User with ID {} successfully deleted.", id);
    }

    @Override
    public Page<UserDto> findAll(Pageable pageable) {
        log.info("Fetching all users with pagination.");
        return userRepository.findAll(pageable)
                .map(mapper::toDto);
    }

    @Override
    public UserDto findById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("User not found with id: " + id));
        return mapper.toDto(user);
    }

    @Override
    public UserDto updateByLogin(String login, UserUpdateDto updateDto) {
        log.info("Attempting to update user with login: {}", login);

        User user = userRepository.findByLogin(login)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with login: " + login));

        checkForImmutableRole(user, updateDto);

        mapper.toEntity(updateDto, user);
        User updatedUser = userRepository.save(user);

        sendNotificationToBroker(
                "User updated", updatedUser);

        log.info("User with login {} successfully updated.", updatedUser.getLogin());
        return mapper.toDto(updatedUser);
    }

    @Override
    public void deleteByLogin(String login) {
        log.info("Attempting to delete user with login: {}", login);

        User userToDelete = userRepository.findByLogin(login)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with login: " + login));

        userRepository.delete(userToDelete);

        sendNotificationToBroker(
                "User deleted", userToDelete);
        log.info("User with login {} successfully deleted.", login);

    }

    @Override
    public UserDto findByLogin(String login) {
        User user = userRepository.findByLogin(login)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with login: " + login));
        return mapper.toDto(user);
    }

    private void checkForImmutableRole(User user, UserUpdateDto updateDto) {
        if (updateDto.getRole() != null
                && !updateDto.getRole().name().equals(user.getRole().name())) {
            throw new ImmutableFieldException("Cannot change role");
        }
    }

    private void sendNotificationToBroker(String eventDescription, User affectedUser) {
        if (affectedUser.getRole().equals(User.Role.USER)) {
            final String userEmail = affectedUser.getEmail() != null
                    ? affectedUser.getEmail()
                    : "blank";
            final String sendingSubject = String.format("%s: %s with login [%s]",
                    USER_EVENT, eventDescription, affectedUser.getLogin());
            final String sendingMessage = String.format(
                    "%s: Login - %s, e-mail - %s, Time - %s",
                    eventDescription, affectedUser.getLogin(), userEmail, LocalDateTime.now());

            List<User> admins = userRepository.findByRole(User.Role.ADMIN);

            for (User admin : admins) {
                NotificationDto notification = new NotificationDto();
                notification.setRecipientEmail(admin.getEmail());
                notification.setSubject(sendingSubject);
                notification.setBody(sendingMessage);

                notificationProducer.sendMessage(notification);
            }
        }
    }
}

