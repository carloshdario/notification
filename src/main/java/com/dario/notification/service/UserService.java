package com.dario.notification.service;


import com.dario.notification.dto.UserNotificationDTO;
import com.dario.notification.entity.User;
import com.dario.notification.messaging.UserNotificationProducer;
import com.dario.notification.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;
    private final UserNotificationProducer producer;

    public UserService(UserRepository repository, UserNotificationProducer producer) {
        this.repository = repository;
        this.producer = producer;
    }

    public User createUser(UserNotificationDTO dto) {
        User user = new User(dto.getName(), dto.getEmail());
        User savedUser = repository.save(user);

        producer.sendNotification(dto);

        return savedUser;
    }
}
