package com.dario.notification.messaging;

import com.dario.notification.config.RabbitMQConfig;
import com.dario.notification.dto.UserNotificationDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class UserNotificationConsumer {

    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void receiveNotification(UserNotificationDTO dto) {
        System.out.println("📩 Mensagem recebida do RabbitMQ!");
        System.out.println("Nome: " + dto.getName());
        System.out.println("Email: " + dto.getEmail());
        System.out.println("✅ Notificação processada!");
    }
}
