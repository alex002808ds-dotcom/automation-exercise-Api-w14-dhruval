package com.automationexercise.api.utils;


import com.automationexercise.api.constant.Path;
import io.restassured.RestAssured;

public class TestUtils {
    public static void setBaseURI() {
        RestAssured.baseURI = Path.BASE_URI;
    }
}
