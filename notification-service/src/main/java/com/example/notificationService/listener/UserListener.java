package com.example.notificationService.listener;

import com.example.notificationService.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserListener {
    public static final String USER_CREATE_TOPIC = "t.user.create";
    public static final String USER_DELETE_TOPIC = "t.user.delete";
    private final EmailService emailService;

    @KafkaListener(topics = USER_CREATE_TOPIC, groupId = "my-application")
    public void userCreateConsumer(String email) {
        emailService.sendUserCreateMessage(email);
    }

    @KafkaListener(topics = USER_DELETE_TOPIC, groupId = "my-application")
    public void userDeleteConsumer(String email) {
        emailService.sendDeleteMessage(email);
    }
}
