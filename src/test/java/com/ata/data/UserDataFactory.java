package com.ata.data;

import com.ata.models.User;
import java.util.Random;

/**
 * Dynamic test data generation.
 * Every user gets a unique email so tests never collide with each other
 * (GoRest rejects duplicate emails with 422).
 */
public class UserDataFactory {

    public static final int NON_EXISTENT_USER_ID = 999999999;

    private static final Random RANDOM = new Random();

    public static User generateUser() {
        String uniqueId = System.currentTimeMillis() + "" + RANDOM.nextInt(10000);

        User user = new User();
        user.setName("Test User " + uniqueId);
        user.setEmail("test.user." + uniqueId + "@example.com");
        user.setGender("male");
        user.setStatus("active");
        return user;
    }
}
