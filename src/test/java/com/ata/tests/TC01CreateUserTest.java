package com.ata.tests;

import com.ata.BaseTest;
import com.ata.data.UserDataFactory;
import com.ata.helpers.UserAssertions;
import com.ata.models.User;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TC01CreateUserTest extends BaseTest {

    @Test
    @DisplayName("TC01: Create user returns 201")
    void createUser() {
        // Arrange: generate a unique user
        User userData = UserDataFactory.generateUser();

        // Act: POST /users
        Response response = userApi.createUser(userData);

        // Assert
        UserAssertions.assertCreateUserResponse(response, userData);
    }
}
