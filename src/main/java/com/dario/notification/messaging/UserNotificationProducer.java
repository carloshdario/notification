package com.dario.notification.messaging;


import com.dario.notification.config.RabbitMQConfig;
import com.dario.notification.dto.UserNotificationDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class UserNotificationProducer {

    private final RabbitTemplate rabbitTemplate;

    public UserNotificationProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendNotification(UserNotificationDTO dto) {
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE_NAME,
                RabbitMQConfig.ROUTING_KEY,
                dto
        );
    }
}
