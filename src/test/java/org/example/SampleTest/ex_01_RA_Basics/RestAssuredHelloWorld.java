package org.example.SampleTest;

import io.restassured.RestAssured;

public class RestAssuredHelloWorld {
    public static void main(String[] args) {
        //https://resrful-booker.herokuapp.com/ping

        RestAssured.given()
                .baseUri("https://resrful-booker.herokuapp.com")
                .basePath("/ping")
                .when()
                .log().all().get()
                .then()
                .log().all().statusCode(201);

    }
}
