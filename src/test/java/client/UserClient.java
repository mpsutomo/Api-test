package client;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class UserClient {
    private static final String PATH = "/users";

    public Response getUsers(Object qty) {
        return given()
                .queryParam("_quantity", qty)
                .when()
                .get(PATH)
                .then()
                .extract()
                .response();
    }

    public Response getUsersNoParam() {
        return given()
                .when()
                .get(PATH)
                .then()
                .extract()
                .response();
    }

    public Response invalidEndpoint() {
        return given()
                .when()
                .get("/userzz")
                .then()
                .extract()
                .response();
    }
}
