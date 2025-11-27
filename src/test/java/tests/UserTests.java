package tests;

import base.BaseTest;
import client.UserClient;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class UserTests extends BaseTest {
    UserClient user = new UserClient();

    @Test public void TC1_validQty() {
        Response r = user.getUsers(10);
        assertEquals(r.statusCode(), 200);
        assertTrue(r.jsonPath().getList("data").size() >= 1);
    }

    @Test public void TC2_minQty() {
        Response r = user.getUsers(1);
        assertEquals(r.statusCode(), 200);
        assertTrue(r.jsonPath().getList("data").size() >= 1);
    }

    @Test public void TC3_zeroQty() {
        Response r = user.getUsers(0);
        assertTrue(r.statusCode() >= 200);
    }

    @Test public void TC4_negativeQty() {
    Response r = user.getUsers(-5);
    assertEquals(r.statusCode(), 200);
    assertEquals(r.jsonPath().getList("data").size(), 10);
    }


    @Test public void TC5_alphaQty() {
        Response r = user.getUsers("abc");
        assertTrue(r.statusCode() >= 400 || r.statusCode() == 200);
    }

    @Test public void TC6_missingParam() {
        Response r = user.getUsersNoParam();
        assertEquals(r.statusCode(), 200);
        assertTrue(r.jsonPath().getList("data").size() >= 1);
    }

    @Test public void TC7_invalidEndpoint() {
        Response r = user.invalidEndpoint();
        assertTrue(r.statusCode() >= 400);
    }
}
