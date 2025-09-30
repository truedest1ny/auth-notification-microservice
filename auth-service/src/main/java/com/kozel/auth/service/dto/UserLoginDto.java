package com.kozel.auth.service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserLoginDto {
    private String login;
    private String password;
}

