package tests.base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import core.config.ConfigManager;

public class BaseTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = ConfigManager.BASE_URL;
    }
}