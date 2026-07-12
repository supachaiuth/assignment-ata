package com.ata.tests;

import com.ata.BaseTest;
import com.ata.data.UserDataFactory;
import com.ata.helpers.UserAssertions;
import com.ata.models.User;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TC06CreateUserInvalidDataTest extends BaseTest {

    @Test
    @DisplayName("TC06: Create user with invalid gender returns 422")
    void createUserWithInvalidGender() {
        // Arrange: valid user, but gender is not male/female
        User invalidData = UserDataFactory.generateUser();
        invalidData.setGender("unknown");

        // Act: POST /users
        Response response = userApi.createUser(invalidData);

        // Assert
        UserAssertions.assertValidationErrorResponse(response);
    }
}
