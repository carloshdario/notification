package com.dario.notification.dto;

public class UserNotificationDTO {

    private String name;
    private String email;

    public UserNotificationDTO() {}

    public UserNotificationDTO(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
