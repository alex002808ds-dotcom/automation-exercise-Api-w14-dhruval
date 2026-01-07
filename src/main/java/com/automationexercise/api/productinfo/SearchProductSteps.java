package com.automationexercise.api.productinfo;


import com.automationexercise.api.utils.TestUtils;
import net.serenitybdd.rest.SerenityRest;

public class SearchProductSteps {


    public void searchProduct(int id) {
        TestUtils.setBaseURI();
        SerenityRest.get("/posts/" + id);
    }
}
