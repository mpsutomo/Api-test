package base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    @BeforeClass
    public void setup() {
        // Use API v2 base path
        RestAssured.baseURI = "https://fakerapi.it/api/v2";
    }
}
