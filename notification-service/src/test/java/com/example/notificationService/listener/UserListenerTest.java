package com.example.notificationService.listener;

import com.example.notificationService.AbstractIntegrationTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.concurrent.TimeUnit;

import static com.example.notificationService.listener.UserListener.USER_CREATE_TOPIC;
import static com.example.notificationService.listener.UserListener.USER_DELETE_TOPIC;
import static org.awaitility.Awaitility.await;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@SpringBootTest
@TestPropertySource(properties = {
        "spring.kafka.consumer.auto-offset-reset=earliest"
})
public class UserListenerTest extends AbstractIntegrationTest {

    @MockitoBean
    private JavaMailSender javaMailSender;

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private UserListener userListener;

    @Test
    void shouldSendCreateEmail() {
        String email = "email@email.com";
        kafkaTemplate.send(USER_CREATE_TOPIC, email);

        await().pollInterval(100, TimeUnit.MILLISECONDS)
                .atMost(20, TimeUnit.SECONDS)
                .untilAsserted(() -> {
                    verify(javaMailSender, times(1)).send(any(SimpleMailMessage.class));
                });
    }

    @Test
    void shouldSendDeleteEmail() {
        String email = "email@email.com";
        kafkaTemplate.send(USER_DELETE_TOPIC, email);

        await().pollInterval(100, TimeUnit.MILLISECONDS)
                .atMost(20, TimeUnit.SECONDS)
                .untilAsserted(() -> {
                    verify(javaMailSender, times(1)).send(any(SimpleMailMessage.class));
                });
    }


}
