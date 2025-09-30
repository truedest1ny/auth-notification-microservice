package com.kozel.mail.config.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "spring.rabbitmq.custom")
@Getter
@Setter
public class RabbitMqConfigProperties {
    private String queueName;
    private String exchangeName;
    private String routingKey;
}
