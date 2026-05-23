package com.mycompany.booking.tests;

import com.mycompany.booking.base.BaseTest;
import com.mycompany.booking.models.Booking;
import com.mycompany.booking.models.BookingResponse;
import com.mycompany.booking.utils.TestDataGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;


@DisplayName("Create Booking API Tests")
public class CreateBookingTest extends BaseTest {

    @Test
    @Tag("smoke")
    @DisplayName("Should create booking with valid data")
    void shouldCreateBookingWithValidData() {
        // Arrange - подготовка данных
        Booking expectedBooking = TestDataGenerator.generateDefaultBooking();
        log.info("Creating booking with data: {}", expectedBooking);

        // Act - выполнение действия
        BookingResponse response = bookingClient.createBooking(expectedBooking);

        // Assert - проверка результата
        assertThat(response).isNotNull();
        assertThat(response.getBookingid())
                .as("Booking ID should be positive")
                .isPositive();

        // Проверяем, что созданное бронирование соответствует отправленному
        Booking createdBooking = response.getBooking();
        assertThat(createdBooking)
                .as("Created booking should match expected booking")
                .usingRecursiveComparison()
                .ignoringFields("bookingid") // игнорируем поле, которого нет в запросе
                .isEqualTo(expectedBooking);

        log.info("Successfully created booking with ID: {}", response.getBookingid());
    }

    @Test
    @Tag("regression")
    @DisplayName("Should create booking with random data")
    void shouldCreateBookingWithRandomData() {
        // Arrange
        Booking expectedBooking = TestDataGenerator.generateRandomBooking();

        // Act
        BookingResponse response = bookingClient.createBooking(expectedBooking);

        // Assert
        assertThat(response).isNotNull();
        assertThat(response.getBookingid()).isPositive();

        Booking createdBooking = response.getBooking();

        // Поэлементная проверка для наглядности в отчетах
        assertThat(createdBooking.getFirstname())
                .as("Firstname mismatch")
                .isEqualTo(expectedBooking.getFirstname());
        assertThat(createdBooking.getLastname())
                .as("Lastname mismatch")
                .isEqualTo(expectedBooking.getLastname());
        assertThat(createdBooking.getTotalprice())
                .as("Totalprice mismatch")
                .isEqualTo(expectedBooking.getTotalprice());
        assertThat(createdBooking.getDepositpaid())
                .as("Depositpaid mismatch")
                .isEqualTo(expectedBooking.getDepositpaid());
        assertThat(createdBooking.getBookingdates())
                .as("Bookingdates mismatch")
                .usingRecursiveComparison()
                .isEqualTo(expectedBooking.getBookingdates());
        assertThat(createdBooking.getAdditionalneeds())
                .as("Additionalneeds mismatch")
                .isEqualTo(expectedBooking.getAdditionalneeds());
    }

    @Test
    @Tag("negative")
    @DisplayName("Should not create booking with missing required fields")
    void shouldNotCreateBookingWithMissingFields() {
        // Arrange - создаем неполный объект (без обязательных полей)
        Booking invalidBooking = Booking.builder()
                .firstname("John") // только имя, остальное null
                .build();

        // Act & Assert
        org.junit.jupiter.api.Assertions.assertThrows(
                Exception.class,
                () -> bookingClient.createBooking(invalidBooking),
                "Should throw exception when creating booking with missing fields"
        );
    }
}
