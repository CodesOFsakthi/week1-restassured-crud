package com.capgemini.apitesting.week1.crud.dummyapi;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetAllEmployeeDataUsingMethod {

    public static void main(String[] args) {

        // Calling the method
        getAllEmployees();
    }

    // Reusable method
    public static void getAllEmployees() {

        Response response = RestAssured.given()
                .when()
                .get("https://dummy.restapiexample.com/api/v1/employees");

        // Validations
        response.then()
                .statusCode(200)
                .log().all();
    }
}