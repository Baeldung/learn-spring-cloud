package com.baeldung.lsc.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class NotificationClient {

    private final RestClient restClient;

    public NotificationClient(@Value("${notification-service.url}") String url) {
        this.restClient = RestClient.create(url);
    }

    public SentNotification send(String recipient, String subject, String content) {
        NotificationRequest request = new NotificationRequest(
            "tasks@baeldung.com", recipient, subject, content);
        return restClient.post()
            .uri("/notification/send")
            .body(request)
            .retrieve()
            .body(SentNotification.class);
    }

    public record NotificationRequest(String sender, String recipient, String subject, String content) {
    }

    public record SentNotification(String recipient, String subject) {
    }
}
