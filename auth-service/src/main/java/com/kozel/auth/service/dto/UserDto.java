package com.kozel.auth.service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String login;
    private Role role;

    public enum Role {
        ADMIN,
        USER,
    }
}
