package com.kozel.mail.service.impl;

import com.kozel.mail.service.NotificationService;
import com.kozel.mail.service.dto.NotificationDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationServiceImpl implements NotificationService {

    private final JavaMailSender mailSender;

    @Override
    public void sendNotification(NotificationDto notificationDto) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(notificationDto.getRecipientEmail());
        message.setSubject(notificationDto.getSubject());
        message.setText(notificationDto.getBody());

        try {
            mailSender.send(message);
            log.info("Notification sent successfully to: {}", notificationDto.getRecipientEmail());
        } catch (Exception e) {
            throw new RuntimeException("Failed to send email", e);
        }
    }
}
