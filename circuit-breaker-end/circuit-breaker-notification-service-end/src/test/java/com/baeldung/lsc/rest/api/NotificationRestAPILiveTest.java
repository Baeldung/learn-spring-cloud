package com.baeldung.lsc.rest.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import com.baeldung.lsc.web.dto.NotificationDto;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClient;

@SpringBootTest
public class NotificationRestAPILiveTest {

    private static final String BASE_URL = "http://localhost:8081/notification";

    private RestClient restClient = RestClient.create();

    @Test
    public void givenNewNotification_whenSend_thenSuccess() {
        NotificationDto newNotification = new NotificationDto(
            "sender@testemail.com",
            "recipient@testemail.com",
            "Test Email",
            "This is a test email.");
        ResponseEntity<NotificationDto> response = restClient.post()
            .uri(BASE_URL + "/send")
            .body(newNotification)
            .retrieve()
            .toEntity(NotificationDto.class);

        assertSame(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("sender@testemail.com", response.getBody().sender());
    }

}
