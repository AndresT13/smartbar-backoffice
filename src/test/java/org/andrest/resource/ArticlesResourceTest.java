package org.andrest.resource;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

@QuarkusTest
class ArticlesResourceTest {

    @Test
    void getsList() {
        given().when().get("/articles")
                .then().statusCode(200)
                .body("[0].name", equalTo("Chardonnay"));
    }

    @Test
    void getsSingle() {
        given().when().get("/articles/4711")
                .then().statusCode(200)
                .body("name", equalTo("Chardonnay"));
    }

    @Test
    void createsReturns201() {
        given().contentType(ContentType.JSON).body("{\"name\":\"x\"}")
                .when().post("/articles")
                .then().statusCode(201);
    }

    @Test
    void updatesAndDeletesReturn200() {
        given().contentType(ContentType.JSON).body("{\"name\":\"x\"}")
                .when().put("/articles/4711")
                .then().statusCode(200);
        given().when().delete("/articles/4711")
                .then().statusCode(200);
    }
}
