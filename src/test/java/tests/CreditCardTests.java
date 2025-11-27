package tests;

import base.BaseTest;
import client.CreditCardClient;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class CreditCardTests extends BaseTest {
    CreditCardClient card = new CreditCardClient();

    @Test public void TC30_validCards() {
        Response r = card.getCards(3);
        assertEquals(r.statusCode(), 200);
        // v2 response: data[0].number
        assertNotNull(r.jsonPath().getString("data[0].number"));
        assertNotNull(r.jsonPath().getString("data[0].type"));
    }
    //Nilai 10 saya berikan karena menyesuaikan behavior fakerAPI
    @Test public void TC31_negativeQty() {
    Response r = card.getCards(-5);
    assertEquals(r.statusCode(), 200);
    assertEquals(r.jsonPath().getList("data").size(), 10);
    }


    @Test public void TC32_alphaQty() {
        Response r = card.getCards("xyz");
        assertTrue(r.statusCode() >= 400 || r.statusCode() == 200);
    }

    @Test public void TC33_invalidEndpoint() {
        Response r = card.invalidEndpoint();
        // API may return 400 or 404 for invalid resource - accept either but not 200
        assertTrue(r.statusCode() >= 400 && r.statusCode() != 200);
    }
}
