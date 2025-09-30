package com.kozel.mail.service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NotificationDto {
    private String recipientEmail;
    private String subject;
    private String body;
}
