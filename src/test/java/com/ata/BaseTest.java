package com.ata;

import com.ata.api.UserApiClient;
import io.github.cdimascio.dotenv.Dotenv;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

/**
 * Shared setup for every test case: base URL + the API client built with the
 * token from .env (never hard-coded, never committed).
 */
public class BaseTest {

    protected static UserApiClient userApi;

    @BeforeAll
    static void setUp() {
        RestAssured.baseURI = "https://gorest.co.in";
        RestAssured.basePath = "/public/v2";

        Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
        String token = dotenv.get("GOREST_API_TOKEN");
        if (token == null || token.isBlank()) {
            throw new IllegalStateException("GOREST_API_TOKEN is missing. Copy .env.example to .env and add your token.");
        }

        userApi = new UserApiClient(token);
    }
}
