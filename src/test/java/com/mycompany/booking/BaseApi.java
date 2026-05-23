package com.mycompany.booking;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class BaseApi {
//https://restful-booker.herokuapp.com/apidoc/index.html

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
                .header("Authorization", "Bearer" + token);
    }

    public static class LoginRequest {
        private String username;
        private String userpassword;

        public LoginRequest(String username, String userpassword) {
            this.username = username;
            this.userpassword = userpassword;
        }

        public String getUserName() {
            return username;
        }

        public void setUserName(String username) {
            this.username = username;
        }

        public String getUserPassword() {
            return userpassword;
        }

        public void setUserPassword(String userpassword) {
            this.userpassword = userpassword;
        }
    }

}
