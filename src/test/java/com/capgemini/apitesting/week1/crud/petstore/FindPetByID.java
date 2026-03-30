package com.capgemini.apitesting.week1.crud.petstore;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class FindPetByID {
 
	@Test
	public void main() {
		// TODO Auto-generated method stub
//		PRE_CONDITIONS
		RestAssured.given()
		.pathParam("petId", 2)
		.formParam("name", "maomao")
		.formParam("status", "available")
		
		
//		HTTPS METHOD
		.when()
			.post("https://petstore.swagger.io/v2/pet/{petId}")
		
		
//		RESPONSE
		.then()
			
				.log().all();

	}

	

}
