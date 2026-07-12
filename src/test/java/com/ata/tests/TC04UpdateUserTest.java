package com.ata.tests;

import com.ata.BaseTest;
import com.ata.data.UserDataFactory;
import com.ata.helpers.UserAssertions;
import com.ata.models.User;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TC04UpdateUserTest extends BaseTest {

    @Test
    @DisplayName("TC04: Update user returns 200")
    void updateUser() {
        // Arrange: pick an existing user id and build new data for it
        int userId = UserAssertions.getExistingUserId(userApi);
        User updateData = UserDataFactory.generateUser();

        // Act: PUT /users/{id}
        Response response = userApi.updateUser(userId, updateData);

        // Assert
        UserAssertions.assertUpdateUserResponse(response, userId, updateData);
    }
}
