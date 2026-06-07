package org.example;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GetUserTest {

    @Test
    public void verifyUserDetails() {

        // Send GET Request
        Response response = RestAssured
                .given()
                .when()
                .get("https://jsonplaceholder.typicode.com/users/1");

        // Print Response
        System.out.println(response.getBody().asPrettyString());

        // Validate Status Code
        Assert.assertEquals(response.getStatusCode(), 200);

        // Validate Response Body
        String username = response.jsonPath().getString("username");
        Assert.assertEquals(username, "Bret");
    }

    @Test
    public void createPost() {

        String body = """
            {
              "title":"Test",
              "body":"REST Assured Demo",
              "userId":1
            }
            """;

        Response response =
                RestAssured.given()
                        .contentType("application/json")
                        .body(body)
                        .post("https://jsonplaceholder.typicode.com/posts");

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 201);
    }
}
