package com.mycompany.booking.client;

import com.mycompany.booking.models.AuthRequest;
import com.mycompany.booking.specs.RequestSpecs;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AuthClient {
    /**
     * Получает токен авторизации
     * @param username логин
     * @param password пароль
     * @return токен или null если авторизация не удалась
     */
    public String getToken(String username, String password) {
        AuthRequest authRequest = new AuthRequest(username, password);

        Response response = given()
                .spec(RequestSpecs.getBaseSpec())
                .body(authRequest)
                .when()
                .post("/auth")
                .then()
                .extract()
                .response();

        // Проверяем, что запрос успешен и токен существует
        if (response.statusCode() == 200) {
            String token = response.path("token");
            if (token != null && !token.isEmpty()) {
                return token;
            }
        }

        throw new RuntimeException("Failed to get auth token. Status code: "
                + response.statusCode() + ", Response: " + response.asString());
    }
}
