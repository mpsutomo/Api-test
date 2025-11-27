package tests;

import base.BaseTest;
import client.BookClient;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class BookTests extends BaseTest {
    BookClient book = new BookClient();

    @Test public void TC20_validBooks() {
        Response r = book.getBooks(5);
        assertEquals(r.statusCode(), 200);
        assertTrue(r.jsonPath().getList("data").size() >= 1);
    }

    @Test public void TC21_negativeQty() {
    Response r = book.getBooks(-5);
    assertEquals(r.statusCode(), 200);
    assertEquals(r.jsonPath().getList("data").size(), 10);
    }
   

    @Test public void TC22_alphaQty() {
        Response r = book.getBooks("abc");
        assertTrue(r.statusCode() >= 400 || r.statusCode() == 200);
    }

    @Test public void TC23_invalidEndpoint() {
        Response r = book.invalidEndpoint();
        assertTrue(r.statusCode() >= 400);
    }
}
