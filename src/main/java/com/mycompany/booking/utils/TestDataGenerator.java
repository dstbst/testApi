package com.mycompany.booking.utils;

import com.mycompany.booking.models.Booking;
import com.mycompany.booking.models.BookingDates;
import com.mycompany.booking.config.TestConfig;

import java.util.UUID;

public class TestDataGenerator {

    private static final TestConfig config = TestConfig.getInstance();

    /**
     * Генерирует случайные тестовые данные для бронирования
     */
    public static Booking generateRandomBooking() {
        return Booking.builder()
                .firstname(generateRandomFirstName())
                .lastname(generateRandomLastName())
                .totalprice(generateRandomPrice())
                .depositpaid(generateRandomBoolean())
                .bookingdates(generateBookingDates())
                .additionalneeds(generateRandomAdditionalNeeds())
                .build();
    }

    /**
     * Генерирует стандартное бронирование для позитивных тестов
     */
    public static Booking generateDefaultBooking() {
        return Booking.builder()
                .firstname("John")
                .lastname("Smith")
                .totalprice(200)
                .depositpaid(true)
                .bookingdates(generateDefaultBookingDates())
                .additionalneeds("Breakfast")
                .build();
    }

    private static String generateRandomFirstName() {
        String[] names = {"James", "Mary", "Robert", "Patricia", "John", "Jennifer"};
        return names[(int) (Math.random() * names.length)] + UUID.randomUUID().toString().substring(0, 5);
    }

    private static String generateRandomLastName() {
        String[] lastNames = {"Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia"};
        return lastNames[(int) (Math.random() * lastNames.length)] + UUID.randomUUID().toString().substring(0, 3);
    }

    private static Integer generateRandomPrice() {
        return 50 + (int) (Math.random() * 950); // от 50 до 1000
    }

    private static Boolean generateRandomBoolean() {
        return Math.random() > 0.5;
    }

    private static String generateRandomAdditionalNeeds() {
        String[] needs = {"Breakfast", "Lunch", "Dinner", "Parking", "WiFi", "None"};
        return needs[(int) (Math.random() * needs.length)];
    }

    private static BookingDates generateBookingDates() {
        return new BookingDates(
                "2024-" + String.format("%02d", 1 + (int) (Math.random() * 11)) + "-01",
                "2024-" + String.format("%02d", 1 + (int) (Math.random() * 11)) + "-10"
        );
    }

    private static BookingDates generateDefaultBookingDates() {
        return new BookingDates(
                config.getProperty("default.checkin.date", "2024-01-01"),
                config.getProperty("default.checkout.date", "2024-01-10")
        );
    }

    // Добавляем этот метод в TestConfig для чтения с дефолтным значением
    // Но для простоты пока так:
    private static class BookingConfig {
        static String getCheckin() { return "2024-01-01"; }
        static String getCheckout() { return "2024-01-10"; }
    }
}
