package stepdefinitions;

import io.cucumber.java.en.When;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PostSteps {

    private Response response;

    @When("user sends GET request to get all posts")
    public void user_sends_get_request_to_get_all_posts() {
        response =
                given()
                        .baseUri("https://jsonplaceholder.typicode.com")
                        .when()
                        .get("/posts");
    }
}