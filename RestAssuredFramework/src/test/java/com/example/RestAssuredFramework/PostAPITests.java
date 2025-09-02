package com.example.RestAssuredFramework;

import io.qameta.allure.restassured.AllureRestAssured;
import org.json.JSONObject;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

public class PostAPITests extends BaseTest {

    @Test(description = "Create new post")
    public void testCreatePost() {
        JSONObject postData = new JSONObject();
        postData.put("title", "foo");
        postData.put("body", "bar");
        postData.put("userId", 1);

        given()
            .filter(new AllureRestAssured())
            .header("Content-Type", "application/json")
            .body(postData.toString())
        .when()
            .post("/posts")
        .then()
            .statusCode(201);
    }
}
