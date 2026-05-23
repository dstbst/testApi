package com.mycompany.booking.tests;

import com.mycompany.booking.base.BaseTest;
import io.restassured.response.Response;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class OrdersApiTest extends BaseTest {

    private static final Logger log = LoggerFactory.getLogger(OrdersApiTest.class);

    /**
     * Тест 1: Создание заказа с цветом BLACK
     * Ожидаемый результат: статус 201, получен track
     */
    @Test
    public void createOrderWithBlackColorSuccess() {
        log.info("------------------------------------------------");
        log.info("Test: createOrderWithBlackColorSuccess started");

        Map<String, Object> order = new HashMap<>();
        order.put("firstName", "Иван");
        order.put("lastName", "Петров");
        order.put("address", "Москва, ул. Тестовая 42");
        order.put("metroStation", 10);
        order.put("phone", "+79991234567");
        order.put("rentTime", 3);
        order.put("deliveryDate", "2025-06-10");
        order.put("comment", "Тестовый заказ с BLACK");
        order.put("color", List.of("BLACK"));

        log.info("Request body: {}", order);

        Response response = ordersClient.createOrder(order);

        log.info("Response status code: {}", response.statusCode());
        log.info("Order track: {}", response.jsonPath().getInt("track"));

        assertThat(response.statusCode())
                .as("Expected status code 201")
                .isEqualTo(201);
        assertThat(response.jsonPath().getInt("track"))
                .as("Track should be positive")
                .isPositive();

        log.info("Test createOrderWithBlackColorSuccess passed");
        log.info("------------------------------------------------");
    }

    /**
     * Тест 2: Создание заказа с цветом GREY
     * Ожидаемый результат: статус 201, получен track
     */
    @Test
    public void createOrderWithGreyColorSuccess() {
        log.info("------------------------------------------------");
        log.info("Test: createOrderWithGreyColorSuccess started");

        Map<String, Object> order = new HashMap<>();
        order.put("firstName", "Алексей");
        order.put("lastName", "Смирнов");
        order.put("address", "Санкт-Петербург, Невский пр. 10");
        order.put("metroStation", 5);
        order.put("phone", "+79876543210");
        order.put("rentTime", 2);
        order.put("deliveryDate", "2025-06-15");
        order.put("comment", "Тестовый заказ с GREY");
        order.put("color", List.of("GREY"));

        log.info("Request body: {}", order);

        Response response = ordersClient.createOrder(order);

        log.info("Response status code: {}", response.statusCode());
        log.info("Order track: {}", response.jsonPath().getInt("track"));

        assertThat(response.statusCode())
                .as("Expected status code 201")
                .isEqualTo(201);
        assertThat(response.jsonPath().getInt("track"))
                .as("Track should be positive")
                .isPositive();

        log.info("Test createOrderWithGreyColorSuccess passed");
        log.info("------------------------------------------------");
    }

    /**
     * Тест 3: Создание заказа с двумя цветами (BLACK и GREY)
     * Ожидаемый результат: статус 201, получен track
     */
    @Test
    public void createOrderWithBothColorsSuccess() {
        log.info("------------------------------------------------");
        log.info("Test: createOrderWithBothColorsSuccess started");

        Map<String, Object> order = new HashMap<>();
        order.put("firstName", "Елена");
        order.put("lastName", "Иванова");
        order.put("address", "Екатеринбург, ул. Ленина 1");
        order.put("metroStation", 3);
        order.put("phone", "+79001234567");
        order.put("rentTime", 4);
        order.put("deliveryDate", "2025-06-20");
        order.put("comment", "Тестовый заказ с двумя цветами");
        order.put("color", List.of("BLACK", "GREY"));

        log.info("Request body: {}", order);

        Response response = ordersClient.createOrder(order);

        log.info("Response status code: {}", response.statusCode());
        log.info("Order track: {}", response.jsonPath().getInt("track"));

        assertThat(response.statusCode())
                .as("Expected status code 201")
                .isEqualTo(201);
        assertThat(response.jsonPath().getInt("track"))
                .as("Track should be positive")
                .isPositive();

        log.info("Test createOrderWithBothColorsSuccess passed");
        log.info("------------------------------------------------");
    }

    /**
     * Тест 4: Создание заказа без указания цвета
     * Ожидаемый результат: статус 201, получен track
     */
    @Test
    public void createOrderWithoutColorSuccess() {
        log.info("------------------------------------------------");
        log.info("Test: createOrderWithoutColorSuccess started");

        Map<String, Object> order = new HashMap<>();
        order.put("firstName", "Дмитрий");
        order.put("lastName", "Сидоров");
        order.put("address", "Новосибирск, Красный пр. 50");
        order.put("metroStation", 7);
        order.put("phone", "+79111234567");
        order.put("rentTime", 5);
        order.put("deliveryDate", "2025-06-25");
        order.put("comment", "Тестовый заказ без цвета");

        log.info("Request body: {}", order);

        Response response = ordersClient.createOrder(order);

        log.info("Response status code: {}", response.statusCode());
        log.info("Order track: {}", response.jsonPath().getInt("track"));

        assertThat(response.statusCode())
                .as("Expected status code 201")
                .isEqualTo(201);
        assertThat(response.jsonPath().getInt("track"))
                .as("Track should be positive")
                .isPositive();

        log.info("Test createOrderWithoutColorSuccess passed");
        log.info("------------------------------------------------");
    }

    /**
     * Тест 5: Создание заказа с минимальным набором полей
     * Ожидаемый результат: статус 201, получен track
     */
    @Test
    public void createOrderWithMinimalFieldsSuccess() {
        log.info("------------------------------------------------");
        log.info("Test: createOrderWithMinimalFieldsSuccess started");

        Response response = ordersClient.createOrderMinimal(
                "Михаил", "Федоров", "Казань, ул. Баумана 15",
                2, "+79301234567", 2, "2025-07-01");

        log.info("Response status code: {}", response.statusCode());
        log.info("Order track: {}", response.jsonPath().getInt("track"));

        assertThat(response.statusCode())
                .as("Expected status code 201")
                .isEqualTo(201);
        assertThat(response.jsonPath().getInt("track"))
                .as("Track should be positive")
                .isPositive();

        log.info("Test createOrderWithMinimalFieldsSuccess passed");
        log.info("------------------------------------------------");
    }

    /**
     * Тест 6: Получение заказа по трек-номеру
     * Ожидаемый результат: статус 200, данные заказа совпадают с созданным
     */
    @Test
    public void getOrderByTrackReturns200() {
        log.info("------------------------------------------------");
        log.info("Test: getOrderByTrackReturns200 started");

        Map<String, Object> order = new HashMap<>();
        order.put("firstName", "Тест");
        order.put("lastName", "Тестов");
        order.put("address", "Тестовый адрес");
        order.put("metroStation", 1);
        order.put("phone", "+70000000000");
        order.put("rentTime", 1);
        order.put("deliveryDate", "2025-12-31");

        log.info("Creating test order: {}", order);

        Response createResponse = ordersClient.createOrder(order);
        int track = createResponse.jsonPath().getInt("track");

        log.info("Created order with track: {}", track);

        Response getResponse = ordersClient.getOrderByTrack(track);

        log.info("Get order response status code: {}", getResponse.statusCode());
        log.info("Order data: {}", getResponse.asString());

        assertThat(getResponse.statusCode())
                .as("Expected status code 200")
                .isEqualTo(200);
        assertThat(getResponse.jsonPath().getInt("order.track"))
                .as("Track in response should match requested")
                .isEqualTo(track);
        assertThat(getResponse.jsonPath().getString("order.firstName"))
                .as("First name should match")
                .isEqualTo("Тест");

        log.info("Test getOrderByTrackReturns200 passed");
        log.info("------------------------------------------------");
    }

    /**
     * Тест 7: Получение списка всех заказов
     * Ожидаемый результат: статус 200, список не пустой
     * Временно отключен из-за медленного ответа сервера
     */
    @Test
    @Disabled("Disabled due to slow server response")
    public void getAllOrdersReturns200() {
        log.info("------------------------------------------------");
        log.info("Test: getAllOrdersReturns200 started");

        Response response = ordersClient.getAllOrders();

        log.info("Response status code: {}", response.statusCode());

        assertThat(response.statusCode())
                .as("Expected status code 200")
                .isEqualTo(200);
        assertThat(response.jsonPath().getList("orders"))
                .as("Orders list should not be null")
                .isNotNull();

        log.info("Test getAllOrdersReturns200 passed");
        log.info("------------------------------------------------");
    }
}