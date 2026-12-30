package org.andrest.resource;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

@QuarkusTest
class TablesResourceTest {

    @Test
    void getsList() {
        given().when().get("/tables")
                .then().statusCode(200)
                .body("[0].name", equalTo("Berlin"));
    }

    @Test
    void getsSingle() {
        given().when().get("/tables/4711")
                .then().statusCode(200)
                .body("name", equalTo("Berlin"));
    }

    @Test
    void createsReturns201() {
        given().contentType(ContentType.JSON).body("{\"name\":\"x\"}")
                .when().post("/tables")
                .then().statusCode(201);
    }

    @Test
    void updatesAndDeletesReturn200() {
        given().contentType(ContentType.JSON).body("{\"name\":\"x\"}")
                .when().put("/tables/4711")
                .then().statusCode(200);
        given().when().delete("/tables/4711")
                .then().statusCode(200);
    }
}
