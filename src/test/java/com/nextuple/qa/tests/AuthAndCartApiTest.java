package com.nextuple.qa.tests;

import com.nextuple.qa.utils.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class AuthAndCartApiTest {

    @BeforeClass(alwaysRun = true)
    public void setup() {
        RestAssured.baseURI = ConfigReader.get("api.base.url");
    }

    @Test(groups = "api", description = "TC_API_04 valid login returns token")
    public void loginSuccess() {
        String body = String.format("{\"username\":\"%s\",\"password\":\"%s\"}",
                ConfigReader.get("api.username"), ConfigReader.get("api.password"));
        given().contentType(ContentType.JSON).body(body)
                .when().post("/auth/login")
                .then().statusCode(anyOf(is(200), is(201)))
                .body("token", notNullValue());
    }

    @Test(groups = "api", description = "TC_API_05 invalid login is rejected")
    public void loginFailure() {
        String body = "{\"username\":\"wrong\",\"password\":\"wrong\"}";
        given().contentType(ContentType.JSON).body(body)
                .when().post("/auth/login")
                .then().statusCode(anyOf(is(400), is(401)));
    }

    @Test(groups = "api", description = "TC_API_06 create a cart (order draft)")
    public void createCart() {
        String body = """
                {"userId":5,"date":"2025-01-01",
                 "products":[{"productId":5,"quantity":1},{"productId":1,"quantity":5}]}
                """;
        given().contentType(ContentType.JSON).body(body)
                .when().post("/carts")
                .then().statusCode(anyOf(is(200), is(201)))
                .body("id", notNullValue());
    }

    @Test(groups = "api", description = "TC_API_07 GET existing cart")
    public void getCart() {
        given().when().get("/carts/1")
                .then().statusCode(200)
                .body("userId", equalTo(1))
                .body("products.size()", greaterThan(0));
    }
}
