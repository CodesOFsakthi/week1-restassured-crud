package com.capgemini.apitesting.week1.crud.dummyapi;

import io.restassured.RestAssured;

public class GetASingleEmployeeData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given()
		
		.when()
		.get("https://dummy.restapiexample.com/api/v1/employee/1")
		
		.then()
		.statusCode(200)
		.log().all();

	}

}
