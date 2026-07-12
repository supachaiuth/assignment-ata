package com.ata.tests;

import com.ata.BaseTest;
import com.ata.helpers.UserAssertions;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TC05DeleteUserTest extends BaseTest {

    @Test
    @DisplayName("TC05: Delete user returns 204")
    void deleteUser() {
        // Arrange: pick an existing user id
        int userId = UserAssertions.getExistingUserId(userApi);

        // Act: DELETE /users/{id}
        Response response = userApi.deleteUser(userId);

        // Assert
        UserAssertions.assertDeleteUserResponse(response, userId);
    }
}
