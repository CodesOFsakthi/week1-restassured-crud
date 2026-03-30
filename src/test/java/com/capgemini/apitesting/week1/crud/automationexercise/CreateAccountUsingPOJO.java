package com.capgemini.apitesting.week1.crud.automationexercise;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class CreateAccountUsingPOJO {

    @Test
    public void createAccount() {

        CreateAccountPayload payload = new CreateAccountPayload();
        payload.name = "Sakthi";
        payload.email = "sakthi" + System.currentTimeMillis() + "@gmail.com";
        payload.password = "Test@123";
        payload.title = "Mr";
        payload.birth_date = "10";
        payload.birth_month = "March";
        payload.birth_year = "1999";
        payload.firstname = "Sakthi";
        payload.lastname = "deku";
        payload.company = "Capgemini";
        payload.address1 = "Street 1";
        payload.address2 = "Street 2";
        payload.country = "India";
        payload.zipcode = "600001";
        payload.state = "Tamil Nadu";
        payload.city = "Chennai";
        payload.mobile_number = "9876543210";

        
        RestAssured.given()
        .header("Content-Type", "application/x-www-form-urlencoded")

        .formParam("name", "Sakthi")
        .formParam("email", "sakthi_test@gmail.com")
        .formParam("password", "Test@123")
        .formParam("title", "Mr")
        .formParam("birth_date", "10")
        .formParam("birth_month", "March")
        .formParam("birth_year", "1999")
        .formParam("firstname", "Sakthi")
        .formParam("lastname", "Kumar")
        .formParam("company", "Capgemini")
        .formParam("address1", "Street 1")
        .formParam("address2", "Street 2")
        .formParam("country", "India")
        .formParam("zipcode", "600001")
        .formParam("state", "Tamil Nadu")
        .formParam("city", "Chennai")
        .formParam("mobile_number", "9876543210")

        .when()
                .post("https://automationexercise.com/api/createAccount")
        .then()
                .statusCode(200)
                .log().all();
    }
}
