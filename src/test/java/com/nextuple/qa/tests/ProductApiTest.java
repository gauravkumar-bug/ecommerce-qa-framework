package com.nextuple.qa.tests;

import com.nextuple.qa.utils.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ProductApiTest {

    @BeforeClass(alwaysRun = true)
    public void setup() {
        RestAssured.baseURI = ConfigReader.get("api.base.url");
    }

    @Test(groups = "api", description = "TC_API_01 GET all products")
    public void getAllProducts() {
        given().when().get("/products")
                .then().statusCode(200)
                .body("size()", greaterThan(0))
                .body("[0].id", notNullValue())
                .time(lessThan(8000L));
    }

    @Test(groups = "api", description = "TC_API_02 GET single product has valid fields")
    public void getSingleProduct() {
        Response r = given().when().get("/products/1");
        Assert.assertEquals(r.statusCode(), 200);
        Assert.assertEquals(r.jsonPath().getInt("id"), 1);
        Assert.assertTrue(r.jsonPath().getDouble("price") > 0, "Price should be positive");
        Assert.assertFalse(r.jsonPath().getString("title").isEmpty());
    }

    @Test(groups = "api", description = "TC_API_03 category filter returns only that category")
    public void filterByCategory() {
        given().when().get("/products/category/jewelery")
                .then().statusCode(200)
                .body("category", everyItem(equalTo("jewelery")));
    }
}
