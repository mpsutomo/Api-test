package client;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class CreditCardClient {
    private static final String PATH = "/creditCards";

    // accept Object so tests can pass int or String
    public Response getCards(Object qty) {
        return given()
                .queryParam("_quantity", qty)
                .when()
                .get(PATH)
                .then()
                .extract()
                .response();
    }

    public Response getCardsNoParam() {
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
                .get("/creditCardzz")
                .then()
                .extract()
                .response();
    }
}
