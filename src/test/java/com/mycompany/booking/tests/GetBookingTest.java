package com.mycompany.booking.tests;
import com.mycompany.booking.base.BaseTest;
import com.mycompany.booking.client.BookingClient;
import com.mycompany.booking.models.Booking;
import com.mycompany.booking.models.BookingResponse;
import com.mycompany.booking.utils.TestDataGenerator;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Get Booking API Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class) // Для демонстрации порядка выполнения
public class GetBookingTest extends BaseTest {

    private static int createdBookingId;
    private static Booking createdBookingData;

    @BeforeAll
    static void createTestBooking() {
        // Создаем бронирование один раз для всех тестов получения
        BookingClient setupClient = new BookingClient(authToken);
        Booking testBooking = TestDataGenerator.generateDefaultBooking();

        BookingResponse response = setupClient.createBooking(testBooking);
        createdBookingId = response.getBookingid();
        createdBookingData = response.getBooking();

        assertThat(createdBookingId)
                .as("Failed to create test booking")
                .isPositive();

        log.info("Created test booking with ID: {}", createdBookingId);
    }

    @Test
    @Order(1)
    @Tag("smoke")
    @DisplayName("Should get existing booking by ID")
    void shouldGetExistingBooking() {
        // Act
        Booking retrievedBooking = bookingClient.getBooking(createdBookingId);

        // Assert
        assertThat(retrievedBooking)
                .as("Retrieved booking should match created booking")
                .usingRecursiveComparison()
                .isEqualTo(createdBookingData);

        log.info("Successfully retrieved booking {}", createdBookingId);
    }

    @Test
    @Order(2)
    @Tag("regression")
    @DisplayName("Should get booking with correct field types")
    void shouldGetBookingWithCorrectFieldTypes() {
        // Act
        Booking retrievedBooking = bookingClient.getBooking(createdBookingId);

        // Assert - проверяем типы полей
        assertThat(retrievedBooking.getFirstname())
                .as("Firstname should be String")
                .isInstanceOf(String.class);

        assertThat(retrievedBooking.getLastname())
                .as("Lastname should be String")
                .isInstanceOf(String.class);

        assertThat(retrievedBooking.getTotalprice())
                .as("Totalprice should be Integer")
                .isInstanceOf(Integer.class);

        assertThat(retrievedBooking.getDepositpaid())
                .as("Depositpaid should be Boolean")
                .isInstanceOf(Boolean.class);

        assertThat(retrievedBooking.getBookingdates())
                .as("Bookingdates should be BookingDates object")
                .isNotNull()
                .satisfies(dates -> {
                    assertThat(dates.getCheckin()).isInstanceOf(String.class);
                    assertThat(dates.getCheckout()).isInstanceOf(String.class);
                });
    }

    @Test
    @Order(3)
    @Tag("negative")
    @DisplayName("Should return 404 when getting non-existent booking")
    void shouldReturn404ForNonExistentBooking() {
        // Arrange
        int nonExistentId = 99999999;

        // Act
        Response response = bookingClient.tryGetNonExistentBooking(nonExistentId);

        // Assert
        assertThat(response.getStatusCode())
                .as("Should return 404 for non-existent booking")
                .isEqualTo(404);

        log.info("Correctly got 404 for non-existent booking ID: {}", nonExistentId);
    }

    @Test
    @Order(4)
    @Tag("negative")
    @DisplayName("Should return 404 when getting booking with invalid ID format")
    void shouldReturn404ForInvalidIdFormat() {
        // Здесь мы должны проверить, что API правильно обрабатывает невалидные ID
        // Но так как наш клиент типизирован, нам нужно использовать другой подход

        // Используем прямой RestAssured без типизации для негативного теста
        Response response = io.restassured.RestAssured
                .given()
                .spec(com.mycompany.booking.specs.RequestSpecs.getBaseSpec())
                .header("Authorization", "Bearer " + authToken)
                .when()
                .get("/booking/abc") // невалидный ID
                .then()
                .extract()
                .response();

        assertThat(response.getStatusCode())
                .as("Should return 404 for invalid ID format")
                .isIn(404, 400); // либо 404 Not Found, либо 400 Bad Request

        log.info("API responded with {} for invalid ID format", response.getStatusCode());
    }
}