package client;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class BookClient {
    private static final String PATH = "/books";

    public Response getBooks(Object qty) {
        return given()
                .queryParam("_quantity", qty)
                .when()
                .get(PATH)
                .then()
                .extract()
                .response();
    }

    public Response invalidEndpoint() {
        return given()
                .when()
                .get("/bookzz")
                .then()
                .extract()
                .response();
    }
}
