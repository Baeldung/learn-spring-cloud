package com.baeldung.lsc.client;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.baeldung.lsc.client.NotificationClient.SentNotification;

import sh.stubborn.contract.stubrunner.StubsMode;
import sh.stubborn.contract.stubrunner.spring.AutoConfigureStubRunner;

@SpringBootTest(properties = "notification-service.url=http://localhost:8090")
@AutoConfigureStubRunner(ids = "com.baeldung:consuming-stubs-notification-service-end:+:stubs:8090", stubsMode = StubsMode.LOCAL)
public class NotificationClientIntegrationTest {

    @Autowired
    NotificationClient notificationClient;

    @Test
    public void whenNotificationSent_thenRecipientAndSubjectReturned() {
        SentNotification sent = notificationClient.send(
            "team@baeldung.com", "Task completed", "Task 1 in Campaign 1 is now done.");

        assertEquals("team@baeldung.com", sent.recipient());
        assertEquals("Task completed", sent.subject());
    }
}
