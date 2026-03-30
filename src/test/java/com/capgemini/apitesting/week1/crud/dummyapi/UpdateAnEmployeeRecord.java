package com.capgemini.apitesting.week1.crud.dummyapi;

import io.restassured.RestAssured;

public class UpdateAnEmployeeRecord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		https://dummy.restapiexample.com/api/v1/update/21
		
		Employee emp = new Employee("test", "123", "23");

		RestAssured.given()
		        .header("Content-Type", "application/json")
		        .body(emp)
		.when()
		        .put("https://dummy.restapiexample.com/api/v1/update/21")
		.then()
		        .statusCode(200)
		        .log().all();
	}

}
