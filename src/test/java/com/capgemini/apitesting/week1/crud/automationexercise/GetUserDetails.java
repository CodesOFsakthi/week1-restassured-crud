package com.capgemini.apitesting.week1.crud.automationexercise;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class GetUserDetails {

    @Test
    public void getUserDetails() {

        RestAssured.given()
                .header("Content-Type", "application/x-www-form-urlencoded")
                .formParam("email", "sakthi237@gmail.com")   // use an existing email

        .when()
                .get("https://automationexercise.com/api/getUserDetailByEmail")

        .then()
                .statusCode(200)
                .log().all();
    }
}

