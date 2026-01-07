package cucumber.steps;


import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.rest.SerenityRest;
import org.hamcrest.Matchers;
import tasks.PostsApiTasks;


public class MyStepsDefs {

    @When("user sends GET request to get all posts")
    public void getAllPosts() {
        PostsApiTasks.getAllPosts();
    }

    @When("user sends GET request for post with id {int}")
    public void getSinglePost(int id) {
        PostsApiTasks.getSinglePost(id);
    }

    @When("user sends POST request to create a post")
    public void createPost() {

        PostsApiTasks.createPost();
    }

    @When("user sends PUT request to update post with id {int}")
    public void updatePost(int id) {
        PostsApiTasks.updatePost(id);
    }

    @When("user sends PATCH request to update title of post with id {int}")
    public void patchPost(int id) {
        PostsApiTasks.patchPost(id);
    }

    @When("user sends DELETE request for post with id {int}")
    public void deletePost(int id) {
        PostsApiTasks.deletePost(id);
    }

    @Then("response status code should be {int}")
    public void verifyStatusCode(int statusCode) {
        SerenityRest.then().statusCode(statusCode);
    }

    @Then("response should contain post id {int}")
    public void verifyPostId(int id) {
        SerenityRest.then().body("id", Matchers.equalTo(id));
    }

    @Then("response should contain title {string}")
    public void verifyTitle(String title) {
        SerenityRest.then().body("title", Matchers.equalTo(title));
    }
}