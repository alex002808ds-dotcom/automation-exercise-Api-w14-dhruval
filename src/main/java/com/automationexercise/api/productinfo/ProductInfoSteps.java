package com.automationexercise.api.productinfo;


import com.automationexercise.api.utils.TestUtils;
import net.serenitybdd.rest.SerenityRest;

public class ProductInfoSteps {
    public void getProducts() {
        TestUtils.setBaseURI();
        SerenityRest.get("/posts");
    }
}
