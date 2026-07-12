package com.ata.tests;

import com.ata.BaseTest;
import com.ata.helpers.UserAssertions;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TC02GetUsersListTest extends BaseTest {

    @Test
    @DisplayName("TC02: Get users list returns 200")
    void getUsersList() {
        // Act: GET /users
        Response response = userApi.listUsers();

        // Assert
        UserAssertions.assertUserListResponse(response);
    }
}
