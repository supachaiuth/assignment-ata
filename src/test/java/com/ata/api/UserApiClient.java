package com.ata.api;

import static io.restassured.RestAssured.given;

import com.ata.models.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

/**
 * Reusable API client for the GoRest /users endpoints.
 * Only POST, PUT and DELETE need the bearer token.
 */
public class UserApiClient {

    private final String token;

    public UserApiClient(String token) {
        this.token = token;
    }

    public Response listUsers() {
        return given().get("/users");
    }

    public Response getUser(int id) {
        return given().get("/users/" + id);
    }

    public Response createUser(User user) {
        return given()
                .header("Authorization", "Bearer " + token)
                .contentType(ContentType.JSON)
                .body(user)
                .post("/users");
    }

    public Response updateUser(int id, User user) {
        return given()
                .header("Authorization", "Bearer " + token)
                .contentType(ContentType.JSON)
                .body(user)
                .put("/users/" + id);
    }

    public Response deleteUser(int id) {
        return given()
                .header("Authorization", "Bearer " + token)
                .delete("/users/" + id);
    }

    public Response deleteUserWithoutAuth(int id) {
        return given().delete("/users/" + id);
    }
}
