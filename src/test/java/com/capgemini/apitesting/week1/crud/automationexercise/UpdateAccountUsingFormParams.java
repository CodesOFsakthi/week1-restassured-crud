package com.capgemini.apitesting.week1.crud.automationexercise;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class UpdateAccountUsingFormParams {

    @Test
    public void updateAccount() {

        RestAssured.given()
                .header("Content-Type", "application/x-www-form-urlencoded")

                .formParam("name", "Sakthi")
                .formParam("email", "sakthi_test@gmail.com")   
                .formParam("password", "Test@123")
                .formParam("title", "Miss")
                .formParam("birth_date", "05")
                .formParam("birth_month", "August")
                .formParam("birth_year", "2004")
                .formParam("firstname", "Sakthivani")
                .formParam("lastname", "Vani")
                .formParam("company", "Capgemini")
                .formParam("address1", "Updated Street 1")
                .formParam("address2", "Updated Street 2")
                .formParam("country", "France")
                .formParam("zipcode", "600123")
                .formParam("state", "Paris")
                .formParam("city", "NewYork")
                .formParam("mobile_number", "9876543210")

        .when()
                .put("https://automationexercise.com/api/updateAccount")

        .then()
                .statusCode(200)
                .log().all();
    }
}