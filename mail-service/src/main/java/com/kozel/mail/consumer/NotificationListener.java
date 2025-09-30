package com.kozel.mail.consumer;

import com.kozel.mail.service.NotificationService;
import com.kozel.mail.service.dto.NotificationDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationListener {

    private final NotificationService notificationService;

    @RabbitListener(queues = "#{queue.name}")
    public void consumeMessage(NotificationDto notificationDto) {
        log.info("Received message from RabbitMQ: {}", notificationDto);
        notificationService.sendNotification(notificationDto);
    }
}
