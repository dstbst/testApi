package com.mycompany.booking;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class BookingApiTest {
    @BeforeAll
    static void setupAll(){
        BaseApi.buildRequestSpecification();
        BaseApi.userToken = BaseApi.loginAndGetToken("admin","password123");
    }

    String bodyReq = """
         
    {
            "firstname" : "Jim",
            "lastname" : "Brown",
            "totalprice" : 111,
            "depositpaid" : true,
            "bookingdates" : {
            "checkin" : "2018-01-01",
            "checkout" : "2019-01-01"
    },
            "additionalneeds" : "Breakfast"
    }
""";

    @Test
    public void createBooking201(){
       BaseApi.givenAuth(BaseApi.userToken)
               .body(bodyReq)
               .when()
               .post("/booking")
               .then()
               .statusCode(201);
    }


}
