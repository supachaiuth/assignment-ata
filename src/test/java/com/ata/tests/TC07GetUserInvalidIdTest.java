package com.ata.tests;

import com.ata.BaseTest;
import com.ata.data.UserDataFactory;
import com.ata.helpers.UserAssertions;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TC07GetUserInvalidIdTest extends BaseTest {

    @Test
    @DisplayName("TC07: Get user with non-existent id returns 404")
    void getUserWithNonExistentId() {
        // Act: GET /users/{id that does not exist}
        Response response = userApi.getUser(UserDataFactory.NON_EXISTENT_USER_ID);

        // Assert
        UserAssertions.assertUserNotFoundResponse(response);
    }
}
