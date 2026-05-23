package com.mycompany.booking.client;

import com.mycompany.booking.specs.RequestSpecs;
import io.restassured.response.Response;
import java.util.Map;

import static io.restassured.RestAssured.given;

/**
 * Клиент для работы с заказами API Яндекс Самокат
 * Базовый URL: https://qa-scooter.praktikum-services.ru
 */
public class OrdersClient {

    private final String courierId; // ID курьера (получается после логина)

    /**
     * Конструктор для неавторизованных запросов (например, создание заказа не требует авторизации)
     */
    public OrdersClient() {
        this.courierId = null;
    }

    /**
     * Конструктор для авторизованных запросов (принятие заказа требует ID курьера)
     * @param courierId ID курьера, полученный при логине
     */
    public OrdersClient(String courierId) {
        this.courierId = courierId;
    }

    /**
     * Создание нового заказа (не требует авторизации)
     * @param orderData Map с полями заказа
     * @return Response для проверки
     *
     * Пример orderData:
     * {
     *   "firstName": "Алексей",
     *   "lastName": "Смирнов",
     *   "address": "ул. Центральная, 42",
     *   "metroStation": 10,
     *   "phone": "+79991234567",
     *   "rentTime": 5,
     *   "deliveryDate": "2025-06-01",
     *   "comment": "Позвонить за час",
     *   "color": ["BLACK", "GREY"]
     * }
     */
    public Response createOrder(Map<String, Object> orderData) {
        return given()
                .spec(RequestSpecs.getBaseSpec())
                .body(orderData)
                .when()
                .post("/api/v1/orders")
                .then()
                .extract()
                .response();
    }

    /**
     * Создание заказа с минимальным набором полей (только обязательные)
     * @param firstName Имя
     * @param lastName Фамилия
     * @param address Адрес
     * @param metroStation ID станции метро
     * @param phone Телефон
     * @param rentTime Время аренды в днях
     * @param deliveryDate Дата доставки
     * @return Response для проверки
     */
    public Response createOrderMinimal(String firstName, String lastName,
                                       String address, int metroStation,
                                       String phone, int rentTime, String deliveryDate) {
        return given()
                .spec(RequestSpecs.getBaseSpec())
                .body(Map.of(
                        "firstName", firstName,
                        "lastName", lastName,
                        "address", address,
                        "metroStation", metroStation,
                        "phone", phone,
                        "rentTime", rentTime,
                        "deliveryDate", deliveryDate
                ))
                .when()
                .post("/api/v1/orders")
                .then()
                .extract()
                .response();
    }

    /**
     * Получение списка всех заказов (не требует авторизации)
     * @return Response с массивом заказов
     */
    public Response getAllOrders() {
        return given()
                .spec(RequestSpecs.getBaseSpec())
                .when()
                .get("/api/v1/orders")
                .then()
                .extract()
                .response();
    }

    /**
     * Получение списка заказов с пагинацией
     * @param limit количество заказов на странице
     * @param page номер страницы
     * @return Response с массивом заказов
     */
    public Response getOrdersWithPagination(int limit, int page) {
        return given()
                .spec(RequestSpecs.getBaseSpec())
                .queryParam("limit", limit)
                .queryParam("page", page)
                .when()
                .get("/api/v1/orders")
                .then()
                .extract()
                .response();
    }

    /**
     * Получение заказа по его трек-номеру
     * @param track трек-номер заказа (возвращается при создании)
     * @return Response с данными заказа
     */
    public Response getOrderByTrack(int track) {
        return given()
                .spec(RequestSpecs.getBaseSpec())
                .queryParam("t", track)
                .when()
                .get("/api/v1/orders/track")
                .then()
                .extract()
                .response();
    }

    /**
     * Получение заказа по его ID (требует авторизации)
     * @param orderId ID заказа
     * @return Response с данными заказа
     */
    public Response getOrderById(int orderId) {
        return given()
                .spec(RequestSpecs.getBaseSpec())
                .when()
                .get("/api/v1/orders/" + orderId)
                .then()
                .extract()
                .response();
    }

    /**
     * Принятие заказа курьером (требует авторизации)
     * @param orderId ID заказа
     * @return Response для проверки
     */
    public Response acceptOrder(int orderId) {
        if (courierId == null) {
            throw new IllegalStateException("Courier ID is required to accept an order");
        }
        return given()
                .spec(RequestSpecs.getBaseSpec())
                .queryParam("courierId", courierId)
                .when()
                .put("/api/v1/orders/accept/" + orderId)
                .then()
                .extract()
                .response();
    }
}