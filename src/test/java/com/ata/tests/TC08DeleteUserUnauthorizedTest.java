package com.ata.tests;

import com.ata.BaseTest;
import com.ata.helpers.UserAssertions;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TC08DeleteUserUnauthorizedTest extends BaseTest {

    @Test
    @DisplayName("TC08: Delete user without auth token returns 401")
    void deleteUserWithoutToken() {
        // Arrange: pick an existing user id
        int userId = UserAssertions.getExistingUserId(userApi);

        // Act: DELETE /users/{id} with no Authorization header
        Response response = userApi.deleteUserWithoutAuth(userId);

        // Assert
        UserAssertions.assertUnauthorizedResponse(response);
    }
}
