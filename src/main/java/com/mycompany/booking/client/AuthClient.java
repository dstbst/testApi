package com.mycompany.booking.client;

import com.mycompany.booking.specs.RequestSpecs;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class AuthClient {

    /**
     * Создание нового курьера (регистрация)
     * @param login логин
     * @param password пароль
     * @param firstName имя курьера
     * @return Response для проверки
     */
    public Response register(String login, String password, String firstName) {
        return given()
                .spec(RequestSpecs.getBaseSpec())
                .body(Map.of(
                        "login", login,
                        "password", password,
                        "firstName", firstName
                ))
                .when()
                .post("/api/v1/courier")
                .then()
                .extract()
                .response();
    }

    /**
     * Авторизация курьера (логин)
     * @param login логин
     * @param password пароль
     * @return id курьера (Integer)
     * @throws RuntimeException если логин не удался
     */
    public Integer login(String login, String password) {
        Response response = given()
                .spec(RequestSpecs.getBaseSpec())
                .body(Map.of(
                        "login", login,
                        "password", password
                ))
                .when()
                .post("/api/v1/courier/login")
                .then()
                .extract()
                .response();

        if (response.statusCode() == 200) {
            // API возвращает: { "id": 431256 }
            return response.jsonPath().getInt("id");
        }

        throw new RuntimeException("Login failed. Status: " + response.statusCode()
                + ", Body: " + response.asString());
    }
}