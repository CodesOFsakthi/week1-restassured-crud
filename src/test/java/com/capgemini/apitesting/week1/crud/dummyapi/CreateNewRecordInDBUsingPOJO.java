package com.capgemini.apitesting.week1.crud.dummyapi;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class CreateNewRecordInDBUsingPOJO {
	@Test

	public void CreateABody(){
		// TODO Auto-generated method stub

		Employee emp = new Employee("test-1", "1234", "24");

		RestAssured.given()
		        .header("Content-Type", "application/json")
		        .body(emp)
		.when()
		        .post("https://dummy.restapiexample.com/api/v1/create")
		.then()
		        .statusCode(200)
		        .log().all();

	}

}
