package com.mycompany.booking;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class BaseApi {
    protected static String BASE_URL = "https://restful-booker.herokuapp.com";
    protected static String userToken;
    protected static RequestSpecification reqSpec;

    protected static void buildRequestSpecification() {
        reqSpec = new RequestSpecBuilder()
                .setBaseUri(BASE_URL)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .build();
    }

    protected static String loginAndGetToken(String username, String password) {
        return given()
                .spec(reqSpec)
                .body(new LoginRequest(username, password))
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .extract()
                .path("token");
    }

    public static RequestSpecification givenAuth(String token) {
        return given()
                .spec(reqSpec)
                .cookie("token", token);  // ← ИСПРАВЛЕНО: вместо Bearer используем Cookie
    }

    public static class LoginRequest {
        private String username;
        private String password;  // ← ИСПРАВЛЕНО: было userpassword

        public LoginRequest(String username, String password) {
            this.username = username;
            this.password = password;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }
}