package com.mycompany.booking.base;

import com.mycompany.booking.client.AuthClient;
import com.mycompany.booking.client.OrdersClient;
import com.mycompany.booking.config.TestConfig;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.assertj.core.api.Assertions.assertThat;

public class BaseTest {
    protected static final Logger log = LoggerFactory.getLogger(BaseTest.class);
    protected static TestConfig config;
    protected static AuthClient authClient;
    protected static Integer courierId;

    protected OrdersClient ordersClient;

    @BeforeAll
    static void globalSetup() {
        config = TestConfig.getInstance();
        authClient = new AuthClient();

        // Логинимся и получаем ID курьера
        courierId = authClient.login(config.getAuthUsername(), config.getAuthPassword());

        assertThat(courierId)
                .as("Courier ID should not be null")
                .isNotNull();

        log.info("Successfully logged in as courier with ID: {}", courierId);
    }

    @BeforeEach
    void testSetup() {
        // Создаём клиента заказов с ID курьера (для авторизованных запросов)
        ordersClient = new OrdersClient(String.valueOf(courierId));
        log.info("Starting test: {}", this.getClass().getSimpleName());
    }
}