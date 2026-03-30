package com.capgemini.apitesting.week1.crud.petstore;

import io.restassured.RestAssured;
import java.util.Arrays;

import org.testng.annotations.Test;

public class AddPetToTheStoreUsingPOJO {
     @Test
    public void get() {

        Pet pet = new Pet();
        pet.setId(101);
        pet.setCategory(new Category(1, "Dog"));
        pet.setName("Tommy");
        pet.setPhotoUrls(Arrays.asList("https://example.com/dog.jpg"));
        pet.setTags(Arrays.asList(new Tag(1, "friendly")));
        pet.setStatus("available");

        RestAssured.given()
                .header("Content-Type", "application/json")
                .body(pet)
        .when()
                .post("https://petstore.swagger.io/v2/pet")
        .then()
                .statusCode(200)
                .log().all();
    }
}