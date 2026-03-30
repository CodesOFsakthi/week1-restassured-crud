package com.capgemini.apitesting.week1.crud.petstore;

import io.restassured.RestAssured;

public class AddPetToTheStore {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String requestBody =   "{\n" +
				"  \"id\": 101,\n" +
				"  \"category\": {\n" +
				"    \"id\": 1,\n" +
				"    \"name\": \"Dog\"\n" +
				"  },\n" +
				"  \"name\": \"Tommy\",\n" +
				"  \"photoUrls\": [\"https://example.com/dog.jpg\"],\n" +
				"  \"tags\": [\n" +
				"    {\n" +
				"      \"id\": 1,\n" +
				"      \"name\": \"friendly\"\n" +
				"    }\n" +
				"  ],\n" +
				"  \"status\": \"available\"\n" +
				"}";
		RestAssured.given()
		.headers("Content-Type", "application/json")
		.body(requestBody)
		
		.when()
			.post("https://petstore.swagger.io/v2/pet")
			
		.then()
			.statusCode(200
					)
			.log().all();
			
	}

}
