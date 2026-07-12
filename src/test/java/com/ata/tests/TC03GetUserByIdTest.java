package com.ata.tests;

import com.ata.BaseTest;
import com.ata.helpers.UserAssertions;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TC03GetUserByIdTest extends BaseTest {

    @Test
    @DisplayName("TC03: Get user by id returns 200")
    void getUserById() {
        // Arrange: pick an existing user id
        int userId = UserAssertions.getExistingUserId(userApi);

        // Act: GET /users/{id}
        Response response = userApi.getUser(userId);

        // Assert
        UserAssertions.assertGetUserResponse(response, userId);
    }
}
