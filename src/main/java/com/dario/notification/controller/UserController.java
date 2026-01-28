package com.dario.notification.controller;


import com.dario.notification.dto.UserNotificationDTO;
import com.dario.notification.entity.User;
import com.dario.notification.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public User createUser(@RequestBody UserNotificationDTO dto) {
        return service.createUser(dto);
    }
}

