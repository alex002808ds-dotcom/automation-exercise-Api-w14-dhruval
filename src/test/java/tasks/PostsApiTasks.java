package tasks;


import io.restassured.RestAssured;
import net.serenitybdd.rest.SerenityRest;

public class PostsApiTasks {

    static {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }
    public static void getAllPosts() {
        SerenityRest
                .given()
                .when()
                .get("/posts");
    }

    public static void getSinglePost(int id) {
        SerenityRest
                .given()
                .when()
                .get("/posts/" + id);
    }

    public static void createPost() {
        String payload = """
                {
                  "title": "foo",
                  "body": "bar",
                  "userId": 1
                }
                """;

        SerenityRest
                .given()
                .header("Content-Type", "application/json")
                .body(payload)
                .when()
                .post("/posts");
    }

    public static void updatePost(int id) {
        String payload = """
                {
                  "id": 1,
                  "title": "foo",
                  "body": "bar",
                  "userId": 1
                }
                """;

        SerenityRest
                .given()
                .header("Content-Type", "application/json")
                .body(payload)
                .when()
                .put("/posts/" + id);
    }

    public static void patchPost(int id) {
        String payload = """
                {
                  "title": "Prime"
                }
                """;

        SerenityRest
                .given()
                .header("Content-Type", "application/json")
                .body(payload)
                .when()
                .patch("/posts/" + id);
    }

    public static void deletePost(int id) {
        SerenityRest
                .given()
                .when()
                .delete("/posts/" + id);
    }
}