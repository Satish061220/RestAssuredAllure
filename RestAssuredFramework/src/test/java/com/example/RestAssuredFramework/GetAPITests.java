package com.example.RestAssuredFramework;


import io.qameta.allure.restassured.AllureRestAssured;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

public class GetAPITests extends BaseTest {

    @Test(description = "Get all posts")
    public void testGetPosts() {
        given()
            .filter(new AllureRestAssured())
        .when()
            .get("/posts")
        .then()
            .statusCode(200);
    }
}
