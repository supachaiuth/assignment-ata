package com.ata.tests;

import com.ata.BaseTest;
import com.ata.data.UserDataFactory;
import com.ata.helpers.UserAssertions;
import com.ata.models.User;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TC09UpdateUserNonExistentIdTest extends BaseTest {

    @Test
    @DisplayName("TC09: Update user with non-existent id returns 404")
    void updateUserWithNonExistentId() {
        // Arrange: valid payload, but the id does not exist
        User updateData = UserDataFactory.generateUser();

        // Act: PUT /users/{id that does not exist}
        Response response = userApi.updateUser(UserDataFactory.NON_EXISTENT_USER_ID, updateData);

        // Assert
        UserAssertions.assertUserNotFoundResponse(response);
    }
}
