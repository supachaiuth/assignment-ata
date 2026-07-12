package com.ata.helpers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.ata.api.UserApiClient;
import com.ata.models.User;
import io.restassured.response.Response;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

/**
 * Assertion helpers shared by every test case.
 * Each helper wraps its assertions in withFailureLog() so a failure prints the
 * real status code and response body — that is what makes a red test easy to diagnose.
 */
public class UserAssertions {

    private static final List<String> VALID_GENDERS = List.of("male", "female");
    private static final List<String> VALID_STATUSES = List.of("active", "inactive");
    private static final Random RANDOM = new Random();

    private static <T> T withFailureLog(String label, Response response, Supplier<T> assertions) {
        try {
            return assertions.get();
        } catch (AssertionError error) {
            System.out.println("FAILED: " + label
                    + " -> status=" + response.getStatusCode()
                    + ", body=" + response.getBody().asString());
            throw error;
        }
    }

    /** Response model validation: every user we get back must have these types/values. */
    public static void validateUserSchema(User user) {
        assertNotNull(user.getId(), "id must not be null");
        assertNotNull(user.getName(), "name must not be null");
        assertNotNull(user.getEmail(), "email must not be null");
        assertTrue(VALID_GENDERS.contains(user.getGender()), "unexpected gender: " + user.getGender());
        assertTrue(VALID_STATUSES.contains(user.getStatus()), "unexpected status: " + user.getStatus());
    }

    public static List<User> assertUserListResponse(Response response) {
        return withFailureLog("GET /users", response, () -> {
            assertEquals(200, response.getStatusCode());

            List<User> users = response.jsonPath().getList("", User.class);
            assertTrue(users.size() > 0, "user list must not be empty");
            users.forEach(UserAssertions::validateUserSchema);

            System.out.println("PASS: GET /users -> found " + users.size() + " users");
            return users;
        });
    }

    public static User assertCreateUserResponse(Response response, User sentData) {
        return withFailureLog("POST /users", response, () -> {
            assertEquals(201, response.getStatusCode());

            User createdUser = response.as(User.class);
            validateUserSchema(createdUser);
            assertEquals(sentData.getName(), createdUser.getName());
            assertEquals(sentData.getEmail(), createdUser.getEmail());
            assertEquals(sentData.getGender(), createdUser.getGender());
            assertEquals(sentData.getStatus(), createdUser.getStatus());

            System.out.println("PASS: POST /users -> created user id " + createdUser.getId());
            return createdUser;
        });
    }

    public static User assertGetUserResponse(Response response, int userId) {
        return withFailureLog("GET /users/" + userId, response, () -> {
            assertEquals(200, response.getStatusCode());

            User user = response.as(User.class);
            validateUserSchema(user);
            assertEquals(userId, user.getId());

            System.out.println("PASS: GET /users/" + userId + " -> user = " + user.getName());
            return user;
        });
    }

    public static User assertUpdateUserResponse(Response response, int userId, User sentData) {
        return withFailureLog("PUT /users/" + userId, response, () -> {
            assertEquals(200, response.getStatusCode());

            User updatedUser = response.as(User.class);
            validateUserSchema(updatedUser);
            assertEquals(userId, updatedUser.getId());
            assertEquals(sentData.getName(), updatedUser.getName());
            assertEquals(sentData.getEmail(), updatedUser.getEmail());
            assertEquals(sentData.getGender(), updatedUser.getGender());
            assertEquals(sentData.getStatus(), updatedUser.getStatus());

            System.out.println("PASS: PUT /users/" + userId + " -> updated to " + updatedUser.getName());
            return updatedUser;
        });
    }

    public static void assertDeleteUserResponse(Response response, int userId) {
        withFailureLog("DELETE /users/" + userId, response, () -> {
            assertEquals(204, response.getStatusCode());
            System.out.println("PASS: DELETE /users/" + userId + " -> deleted");
            return null;
        });
    }

    public static void assertValidationErrorResponse(Response response) {
        withFailureLog("validation error (422)", response, () -> {
            assertEquals(422, response.getStatusCode());
            System.out.println("PASS: got 422 as expected -> " + response.getBody().asString());
            return null;
        });
    }

    public static void assertUserNotFoundResponse(Response response) {
        withFailureLog("user not found (404)", response, () -> {
            assertEquals(404, response.getStatusCode());
            System.out.println("PASS: got 404 as expected -> user not found");
            return null;
        });
    }

    public static void assertUnauthorizedResponse(Response response) {
        withFailureLog("unauthorized (401)", response, () -> {
            assertEquals(401, response.getStatusCode());
            System.out.println("PASS: got 401 as expected -> unauthorized");
            return null;
        });
    }

    /**
     * Arrange helper: pick a random existing user id from GET /users.
     * We read an existing id instead of creating one first because GoRest is
     * eventually consistent — a user created a moment ago can still return 404.
     */
    public static int getExistingUserId(UserApiClient userApi) {
        List<User> users = assertUserListResponse(userApi.listUsers());
        return users.get(RANDOM.nextInt(users.size())).getId();
    }
}
