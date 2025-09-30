package com.kozel.auth.service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCreateDto {
    private String email;
    private String login;
    private String password;
}
