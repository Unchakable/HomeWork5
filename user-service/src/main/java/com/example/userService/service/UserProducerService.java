package com.example.userService.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserProducerService {
    public static final String USER_CREATE_TOPIC = "t.user.create";
    public static final String USER_DELETE_TOPIC = "t.user.delete";

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendMassageCreateUser(String email){
        kafkaTemplate.send(USER_CREATE_TOPIC, email);
    }

    public void sendMassageDeleteUser(String email){
        kafkaTemplate.send(USER_DELETE_TOPIC, email);
    }
}
