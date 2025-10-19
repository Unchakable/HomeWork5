package com.example.notificationService.controller;

import com.example.notificationService.service.EmailService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@Slf4j
@RestController
@RequestMapping("/api/mail")
@RequiredArgsConstructor
public class MailController {

    private EmailService emailService;

    @RequestMapping("/api/mail/create")
    @PostMapping
    public ResponseEntity<?> sendMessageCreate(@RequestBody @Valid String email) {
        try {
            emailService.sendUserCreateMessage(email);
            return ResponseEntity.status(HttpStatus.OK).build();
        } catch (Exception e) {
            log.error("error send create massage, email = {}", email);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e);
        }
    }

    @RequestMapping("/api/mail/delete")
    @PostMapping
    public ResponseEntity<?> sendMessageDelete(@RequestBody @Valid String email) {
        try {
            emailService.sendDeleteMessage(email);
            return ResponseEntity.status(HttpStatus.OK).build();
        } catch (Exception e) {
            log.error("error send delete massage, email = {}", email);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e);
        }
    }

}
