package com.kozel.auth.service;

import com.kozel.auth.service.dto.NotificationDto;

public interface NotificationProducer {
    void sendMessage(NotificationDto notificationDto);
}
