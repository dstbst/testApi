package com.mycompany.booking.base;

import com.mycompany.booking.client.AuthClient;
import com.mycompany.booking.client.BookingClient;
import com.mycompany.booking.config.TestConfig;
import com.mycompany.booking.utils.TestDataGenerator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.assertj.core.api.Assertions.assertThat;

public class BaseTest {
    protected static final Logger log = LoggerFactory.getLogger(BaseTest.class);
    protected static TestConfig config;
    protected static AuthClient authClient;
    protected static String authToken;

    protected BookingClient bookingClient;

    @BeforeAll
    static void globalSetup() {
        // Инициализация конфигурации
        config = TestConfig.getInstance();
        authClient = new AuthClient();

        // Получаем токен с явной проверкой
        authToken = authClient.getToken(
                config.getAuthUsername(),
                config.getAuthPassword()
        );

        // Проверяем, что токен получен (обработка ошибок)
        assertThat(authToken)
                .as("Auth token should not be null or empty")
                .isNotNull()
                .isNotEmpty();

        log.info("Successfully obtained auth token");
    }

    @BeforeEach
    void testSetup() {
        // Каждый тест получает новый клиент с токеном
        bookingClient = new BookingClient(authToken);
        log.info("Starting test: {}", this.getClass().getSimpleName());
    }
}
