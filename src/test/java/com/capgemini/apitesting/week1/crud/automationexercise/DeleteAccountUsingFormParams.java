package com.capgemini.apitesting.week1.crud.automationexercise;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class DeleteAccountUsingFormParams {

    @Test
    public void deleteAccount() {

        RestAssured.given()
                .header("Content-Type", "application/x-www-form-urlencoded")

                .formParam("email", "sakthi_test@gmail.com")   
                .formParam("password", "Test@123")            

        .when()
                .delete("https://automationexercise.com/api/deleteAccount")

        .then()
                
                .log().all();
    }
}
