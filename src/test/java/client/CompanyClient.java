package client;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class CompanyClient {
    private static final String PATH = "/companies";

    public Response getCompanies(Object qty) {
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
                .get("/companyzz")
                .then()
                .extract()
                .response();
    }
}
