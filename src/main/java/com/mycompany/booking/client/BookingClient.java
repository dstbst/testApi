package com.mycompany.booking.client;

import com.mycompany.booking.models.Booking;
import com.mycompany.booking.models.BookingResponse;
import com.mycompany.booking.specs.RequestSpecs;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class BookingClient {

    private final String token;

    public BookingClient(String token) {
        this.token = token;
    }

    /**
     * Создает новое бронирование
     * @param booking данные бронирования
     * @return BookingResponse с id и данными созданного бронирования
     */
    public BookingResponse createBooking(Booking booking) {
        Response response = given()
                .spec(RequestSpecs.getBaseSpec())
                .header("Authorization", "Bearer " + token)
                .body(booking)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract()
                .response();

        return response.as(BookingResponse.class);
    }

    /**
     * Получает бронирование по ID
     * @param bookingId ID бронирования
     * @return Booking объект
     */
    public Booking getBooking(int bookingId) {
        return given()
                .spec(RequestSpecs.getBaseSpec())
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .extract()
                .as(Booking.class);
    }

    /**
     * Пытается получить несуществующее бронирование
     * @param bookingId несуществующий ID
     * @return Response для проверки статуса
     */
    public Response tryGetNonExistentBooking(int bookingId) {
        return given()
                .spec(RequestSpecs.getBaseSpec())
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/booking/" + bookingId);
    }
}
