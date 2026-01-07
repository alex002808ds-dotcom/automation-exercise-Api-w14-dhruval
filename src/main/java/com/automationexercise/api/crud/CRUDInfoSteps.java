package com.automationexercise.api.crud;


import com.automationexercise.api.constant.EndPoints;
import com.automationexercise.api.model.UserPojo;
import com.automationexercise.api.utils.TestUtils;
import net.serenitybdd.rest.SerenityRest;

public class CRUDInfoSteps {


    public void createPost(String title, String body, int userId) {
        TestUtils.setBaseURI();


        UserPojo user = new UserPojo();
        user.setTitle(title);
        user.setBody(body);
        user.setUserId(userId);


        SerenityRest.given()
                .header("Content-Type", "application/json")
                .body(user)
                .post(EndPoints.CREATE_POST);
    }


    public void getAllPosts() {
        TestUtils.setBaseURI();
        SerenityRest.get(EndPoints.GET_ALL_POSTS);
    }


    public void deletePost(int id) {
        TestUtils.setBaseURI();
        SerenityRest.delete(EndPoints.DELETE_POST, id);
    }
}
