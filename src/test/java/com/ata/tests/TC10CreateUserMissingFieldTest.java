package com.ata.tests;

import com.ata.BaseTest;
import com.ata.data.UserDataFactory;
import com.ata.helpers.UserAssertions;
import com.ata.models.User;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TC10CreateUserMissingFieldTest extends BaseTest {

    @Test
    @DisplayName("TC10: Create user without required field (email) returns 422")
    void createUserWithoutEmail() {
        // Arrange: drop the required email field (null fields are left out of the body)
        User invalidData = UserDataFactory.generateUser();
        invalidData.setEmail(null);

        // Act: POST /users
        Response response = userApi.createUser(invalidData);

        // Assert
        UserAssertions.assertValidationErrorResponse(response);
    }
}
