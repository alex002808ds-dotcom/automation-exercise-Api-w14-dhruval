package crudtest;


import net.serenitybdd.junit.runners.SerenityRunner;
import net.serenitybdd.rest.SerenityRest;
import org.hamcrest.Matchers;
import org.junit.Test;
import org.junit.runner.RunWith;
import tasks.PostsApiTasks;
import testbase.TestBase;


@RunWith(SerenityRunner.class)
public class UserCRUDTest extends TestBase {

    @Test
    public void createPostTest() {
        PostsApiTasks.createPost();

        SerenityRest.then()
                .statusCode(201)
                .body("title", Matchers.equalTo("foo"));
    }

    @Test
    public void getAllPostsTest() {
        PostsApiTasks.getAllPosts();

        SerenityRest.then()
                .statusCode(200)
                .body("size()", Matchers.greaterThan(0));
    }

    @Test
    public void getSinglePostTest() {
        PostsApiTasks.getSinglePost(1);

        SerenityRest.then()
                .statusCode(200)
                .body("id", Matchers.equalTo(1));
    }

    @Test
    public void updatePostTest() {
        PostsApiTasks.updatePost(1);

        SerenityRest.then()
                .statusCode(200)
                .body("title", Matchers.equalTo("foo"));
    }

    @Test
    public void patchPostTest() {
        PostsApiTasks.patchPost(1);

        SerenityRest.then()
                .statusCode(200)
                .body("title", Matchers.equalTo("Prime"));
    }

    @Test
    public void deletePostTest() {
        PostsApiTasks.deletePost(1);

        SerenityRest.then()
                .statusCode(200);
    }
}