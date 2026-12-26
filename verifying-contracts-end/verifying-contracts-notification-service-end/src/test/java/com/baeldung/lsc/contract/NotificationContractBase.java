package com.baeldung.lsc.contract;

import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mockito;

import com.baeldung.lsc.service.EmailService;
import com.baeldung.lsc.web.controller.NotificationController;

import io.restassured.module.mockmvc.RestAssuredMockMvc;

public abstract class NotificationContractBase {

    @BeforeEach
    public void setup() {
        EmailService emailService = Mockito.mock(EmailService.class);
        RestAssuredMockMvc.standaloneSetup(new NotificationController(emailService));
    }
}
