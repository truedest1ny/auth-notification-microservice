package com.kozel.mail.service;

import com.kozel.mail.service.dto.NotificationDto;

public interface NotificationService {
    void sendNotification(NotificationDto notificationDto);
}
