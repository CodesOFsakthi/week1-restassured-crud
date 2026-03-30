package com.capgemini.apitesting.week1.crud.dummyapi;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class CreateNewRecordInDB {
	@Test

	public void createProject() {
		
		File file = new File("src/test/resources/data.json");
		// TODO Auto-generated method stub
		RestAssured.given()
		.headers("Content-Type", "application/json")
		.body(file)
		.when()
		.post("https://dummy.restapiexample.com/api/v1/create")
		
		.then()
		.statusCode(200)
		.log().all();
	}

}
