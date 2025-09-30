package com.kozel.auth.service.impl;

import com.kozel.auth.config.properties.RabbitMqConfigProperties;
import com.kozel.auth.service.NotificationProducer;
import com.kozel.auth.service.dto.NotificationDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class NotificationProducerImpl implements NotificationProducer {

    private final RabbitMqConfigProperties rabbitMqConfigProperties;
    private final RabbitTemplate rabbitTemplate;

    @Override
    public void sendMessage(NotificationDto notificationDto) {
        log.info("Sending message to RabbitMQ: {}", notificationDto);
        rabbitTemplate.convertAndSend(
                rabbitMqConfigProperties.getExchangeName(),
                rabbitMqConfigProperties.getRoutingKey(),
                notificationDto
        );
    }
}
