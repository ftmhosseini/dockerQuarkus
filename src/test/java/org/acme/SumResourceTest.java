package org.acme;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;
import static io.restassured.RestAssured.given;

@QuarkusTest
public class SumResourceTest {

    @Test
    public void testAddNumbers() {
        // Test POST /sum?a=10&b=20
        // given()
        //         .queryParam("a", 10)
        //         .queryParam("b", 20)
        //         .post("/sum")
        //         .then()
        //         .statusCode(200)
        //         .body("number1", is(10))
        //         .body("number2", is(20))
        //         .body("result", is(30));
        // Create JSON request body
        String jsonBody = """
        {
            "number1": 10,
            "number2": 20
        }
        """;

        given()
            .contentType("application/json") // Important for POST with JSON body
            .body(jsonBody)
        .when()
            .post("/sum")
        .then()
            .statusCode(200) // Expect success
            .log().body();  // Log response for verification
   
    }

    @Test
    public void testGetAll() {
        // First, add a sum
        // given()
        //         .queryParam("a", 5)
        //         .queryParam("b", 7)
        //         .post("/sum")
        //         .then()
        //         .statusCode(200);

        // // Test GET /sum
        // get("/sum")
        //         .then()
        //         .statusCode(200)
        //         .body("[0].number1", is(5))
        //         .body("[0].number2", is(7))
        //         .body("[0].result", is(12));
        given()
        .when()
            .get("/sum")
        .then()
            .statusCode(200)
            .log().body();
    }
}
