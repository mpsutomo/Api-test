package tests;

import base.BaseTest;
import client.CompanyClient;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class CompanyTests extends BaseTest {
    CompanyClient company = new CompanyClient();

    @Test public void TC40_validCompanies() {
        Response r = company.getCompanies(5);
        assertEquals(r.statusCode(), 200);
        assertTrue(r.jsonPath().getList("data").size() >= 1);
    }

    @Test public void TC41_negativeQty() {
    Response r = company.getCompanies(-5);
    assertEquals(r.statusCode(), 200);
    assertEquals(r.jsonPath().getList("data").size(), 10);
    }

    

    @Test public void TC42_alphaQty() {
        Response r = company.getCompanies("abc");
        assertTrue(r.statusCode() >= 400 || r.statusCode() == 200);
    }

    @Test public void TC43_invalidEndpoint() {
        Response r = company.invalidEndpoint();
        assertTrue(r.statusCode() >= 400);
    }
}
