package com.baeldung.lsc.web.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baeldung.lsc.service.EmailService;
import com.baeldung.lsc.web.dto.NotificationDto;

@RestController
@RequestMapping(value = "/notification")
public class NotificationController {

    private EmailService emailService;

    public NotificationController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping("/send")
    public ResponseEntity<NotificationDto> send(@RequestBody NotificationDto notification) {
        if (!StringUtils.hasText(notification.recipient())) {
            return ResponseEntity.badRequest().build();
        }
        emailService.send(notification);
        return ResponseEntity.ok(notification);
    }

}
